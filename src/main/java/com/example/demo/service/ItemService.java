package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Item;
import com.example.demo.repository.ItemRepository;
import com.example.demo.utils.SQLGen;

@Service
public class ItemService {

    private final ItemRepository repo;

    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public List<Item> search(String keyword, Integer maxPrice, Integer categoryId, String sort) {

        Specification<Item> spec = Specification
                .where(SQLGen.itemHasKeyword(keyword))
                .and(SQLGen.hasMaxPrice(maxPrice))
                .and(SQLGen.itemHasCategory(categoryId));

        Sort sortOrder = "priceAsc".equals(sort)
                ? Sort.by("price").ascending()
                : Sort.unsorted();

        return repo.findAll(spec, sortOrder);
    }
}

