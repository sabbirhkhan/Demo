package com.example.demo.inventory;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
	Optional<Item> findBySkuIgnoreCase(String sku);

	Page<Item> findByNameContainingIgnoreCaseOrSkuContainingIgnoreCase(
			String name,
			String sku,
			Pageable pageable
	);
}

