package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Category;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.utils.SQLGen;

@Service
public class CategoryService {

    private final CategoryRepository repo;

    public CategoryService(CategoryRepository repo) {
        this.repo = repo;
    }

    public List<Category> search(String keyword,Integer id, String sort) {

		Sort sortOrder = null;

		Specification<Category> spec = Specification
				.where(SQLGen.categoryHasKeyword(keyword))
				.and(SQLGen.categoryHasID(id));

		if ("idAsc".equals(sort)) {
			sortOrder = Sort.by("id").ascending();
		} else if ("idDesc".equals(sort)) {
			sortOrder = Sort.by("id").descending();
		} else {
			Sort.unsorted();
		}

        return repo.findAll(spec, sortOrder);
    }
}

