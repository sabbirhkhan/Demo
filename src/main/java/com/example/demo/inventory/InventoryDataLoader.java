package com.example.demo.inventory;

import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryDataLoader implements CommandLineRunner {

	private final ItemRepository itemRepository;

	@Override
	public void run(String... args) {
		if (itemRepository.count() > 0) {
			return;
		}

		Item item1 = new Item();
		item1.setSku("SKU-001");
		item1.setName("Sample Item 1");
		item1.setDescription("Example inventory item.");
		item1.setQuantity(10);
		item1.setUnitPrice(new BigDecimal("19.99"));
		item1.setLocation("Aisle 1");

		Item item2 = new Item();
		item2.setSku("SKU-002");
		item2.setName("Sample Item 2");
		item2.setDescription("Another sample item.");
		item2.setQuantity(5);
		item2.setUnitPrice(new BigDecimal("9.50"));
		item2.setLocation("Aisle 2");

		itemRepository.save(item1);
		itemRepository.save(item2);
	}
}

