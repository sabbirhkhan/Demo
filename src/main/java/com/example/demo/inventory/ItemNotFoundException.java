package com.example.demo.inventory;

public class ItemNotFoundException extends RuntimeException {
	public ItemNotFoundException(long id) {
		super("Item not found: " + id);
	}
}

