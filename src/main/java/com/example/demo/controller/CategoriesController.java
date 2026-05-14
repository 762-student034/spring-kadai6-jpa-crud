package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Category;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.utils.SortUtil;

@Controller
public class CategoriesController {
	private final CategoryRepository categoryRepository;
	private final SortUtil sortUtil;

	public CategoriesController(
			CategoryRepository categoryRepository,
			SortUtil sortUtil) {
		this.categoryRepository = categoryRepository;
		this.sortUtil = sortUtil;
	}

	@GetMapping("/categories")
	public String index(
			@RequestParam(required = false) String keyword,
			@RequestParam(required = false) String sort,
			@RequestParam(required = false) Integer id,
			Model model) {
		//		List<Category> categories = sortUtil.filterCategories(sort, keyword, id);

	    if (sort == null || sort.isEmpty()) {
	        sort = "idAsc";
	    }
	    List<Category> categories = sortUtil.filterCategories(sort, keyword, id);

		model.addAttribute("categories", categories);
		model.addAttribute("keyword", keyword);
		model.addAttribute("categoryId", id);

		return "categories";
	}
	
	@GetMapping("/categories/add")
	public String create() {
		return "addCategory";
	}
	
	@PostMapping("/categories")
	public String store(
	        @RequestParam String name
	) {
	    if (name != null && !name.isEmpty()) {
	        Category category = new Category();
	        category.setName(name);
	        categoryRepository.save(category);
	    }

	    return "redirect:/categories";
	}
	
	@GetMapping("/categories/{id}/edit")
	public String edit(
			@PathVariable Integer id,
			Model model
			) {
		
		Category category = categoryRepository.findById(id).orElse(null);
		
		if (category != null) {
		model.addAttribute("category", category);
		}
		
		return "editCategory";
	}
	
	@PostMapping("/categories/{id}/update")
	public String update(
			@PathVariable Integer id,
			@RequestParam String name,
			Model model
			) {
		
		Category category = categoryRepository.findById(id).orElse(null);
		
		if (category != null) {
		category.setId(id);
		category.setName(name);
		categoryRepository.save(category);
		}
		
		return "redirect:/categories";
	}
	
	@PostMapping("/categories/{id}/delete")
	public String delete(
			@PathVariable Integer id,	
			Model model
			) {
		
		Category category = categoryRepository.findById(id).orElse(null);
		
		if (category != null) {
		categoryRepository.deleteById(id);
		}
		
		return "redirect:/categories";
	}

}
