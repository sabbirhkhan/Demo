package com.example.demo.inventory;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemController {
	private final ItemService itemService;

	@GetMapping
	public String list(
			@RequestParam(value = "q", required = false) String q,
			@PageableDefault(size = 10, sort = "name") Pageable pageable,
			Model model
	) {
		Page<Item> page = itemService.search(q, pageable);
		model.addAttribute("page", page);
		model.addAttribute("q", q == null ? "" : q);
		return "items/list";
	}

	@GetMapping("/new")
	public String createForm(Model model) {
		model.addAttribute("item", new Item());
		model.addAttribute("mode", "create");
		return "items/form";
	}

	@PostMapping
	public String create(
			@Valid @ModelAttribute("item") Item item,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes
	) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("mode", "create");
			return "items/form";
		}
		try {
			Item saved = itemService.create(item);
			redirectAttributes.addFlashAttribute("success", "Item created");
			return "redirect:/items/" + saved.getId();
		} catch (DuplicateSkuException e) {
			bindingResult.rejectValue("sku", "duplicate", e.getMessage());
			model.addAttribute("mode", "create");
			return "items/form";
		}
	}

	@GetMapping("/{id}")
	public String view(@PathVariable("id") long id, Model model) {
		model.addAttribute("item", itemService.getById(id));
		return "items/view";
	}

	@GetMapping("/{id}/edit")
	public String editForm(@PathVariable("id") long id, Model model) {
		model.addAttribute("item", itemService.getById(id));
		model.addAttribute("mode", "edit");
		return "items/form";
	}

	@PostMapping("/{id}")
	public String update(
			@PathVariable("id") long id,
			@Valid @ModelAttribute("item") Item item,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes
	) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("mode", "edit");
			return "items/form";
		}
		try {
			itemService.update(id, item);
			redirectAttributes.addFlashAttribute("success", "Item updated");
			return "redirect:/items/" + id;
		} catch (DuplicateSkuException e) {
			bindingResult.rejectValue("sku", "duplicate", e.getMessage());
			model.addAttribute("mode", "edit");
			return "items/form";
		}
	}

	@PostMapping("/{id}/delete")
	public String delete(@PathVariable("id") long id, RedirectAttributes redirectAttributes) {
		itemService.delete(id);
		redirectAttributes.addFlashAttribute("success", "Item deleted");
		return "redirect:/items";
	}
}

