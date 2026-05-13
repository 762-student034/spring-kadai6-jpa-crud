package com.example.demo.utils;

import org.springframework.data.jpa.domain.Specification;

import com.example.demo.entity.Item;

public class SQLGen {

	public static Specification<Item> hasKeyword(String keyword) {
		return (root, query, cb) -> keyword == null || keyword.isEmpty()
				? null
				: cb.like(cb.lower(root.get("name")), "%" + keyword.toLowerCase() + "%");
	}

	public static Specification<Item> hasMaxPrice(Integer maxPrice) {
		return (root, query, cb) -> maxPrice == null
				? null
				: cb.lessThanOrEqualTo(root.get("price"), maxPrice);
	}

	public static Specification<Item> hasCategory(Integer categoryId) {
		return (root, query, cb) -> categoryId == null
				? null
				: cb.equal(root.get("categoryId"), categoryId);
	}
}
