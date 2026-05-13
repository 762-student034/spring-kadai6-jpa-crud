package com.example.demo.utils;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Item;
import com.example.demo.repository.ItemRepository;

@Service
public class SortUtil {

    private final ItemRepository itemRepository;

    public SortUtil(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<Item> filterItems(String sort, String keyword, Integer maxPrice, Integer categoryId) {

        Specification<Item> spec = Specification
                .where(SQLGen.hasKeyword(keyword))
                .and(SQLGen.hasMaxPrice(maxPrice))
                .and(SQLGen.hasCategory(categoryId));

        Sort sortOrder = "priceAsc".equals(sort)
                ? Sort.by("price").ascending()
                : Sort.unsorted();

        return itemRepository.findAll(spec, sortOrder);
    }
}
