package com.example.demo.inventory;

import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ItemService {
	private final ItemRepository itemRepository;

	@Transactional(readOnly = true)
	public Page<Item> search(String q, Pageable pageable) {
		String query = (q == null) ? "" : q.trim();
		if (query.isBlank()) {
			return itemRepository.findAll(pageable);
		}
		return itemRepository.findByNameContainingIgnoreCaseOrSkuContainingIgnoreCase(query, query, pageable);
	}

	@Transactional(readOnly = true)
	public Item getById(long id) {
		return itemRepository.findById(id).orElseThrow(() -> new ItemNotFoundException(id));
	}

	@Transactional
	public Item create(Item item) {
		ensureSkuUnique(item.getSku(), null);
		return itemRepository.save(item);
	}

	@Transactional
	public Item update(long id, Item incoming) {
		Item existing = getById(id);
		ensureSkuUnique(incoming.getSku(), existing.getId());

		existing.setSku(incoming.getSku());
		existing.setName(incoming.getName());
		existing.setDescription(incoming.getDescription());
		existing.setQuantity(incoming.getQuantity());
		existing.setUnitPrice(incoming.getUnitPrice());
		existing.setLocation(incoming.getLocation());

		return itemRepository.save(existing);
	}

	@Transactional
	public void delete(long id) {
		if (!itemRepository.existsById(id)) {
			throw new ItemNotFoundException(id);
		}
		itemRepository.deleteById(id);
	}

	private void ensureSkuUnique(String sku, Long currentIdOrNull) {
		if (sku == null || sku.isBlank()) return;

		itemRepository.findBySkuIgnoreCase(sku.trim()).ifPresent(found -> {
			if (currentIdOrNull == null || !Objects.equals(found.getId(), currentIdOrNull)) {
				throw new DuplicateSkuException(sku);
			}
		});
	}
}

