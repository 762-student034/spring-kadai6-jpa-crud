package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Category;
import com.example.demo.entity.Item;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ItemRepository;
import com.example.demo.utils.SortUtil;

@Controller
public class ItemController {
	private final ItemRepository itemRepository;
	private final CategoryRepository categoryRepository;
	private final SortUtil sortUtil;

	public ItemController(
			ItemRepository itemRepository,
			CategoryRepository categoryRepository,
			SortUtil sortUtil) {
		this.itemRepository = itemRepository;
		this.categoryRepository = categoryRepository;
		this.sortUtil = sortUtil;
	}

	@GetMapping({ "/", "/items" })
	public String index(
			@RequestParam(required = false) Integer maxPrice,
			@RequestParam(required = false) String keyword,
			@RequestParam(required = false) String sort,
			@RequestParam(required = false) Integer categoryId,
			Model model) {
		//		List<Item> itemList = itemRepository.findAll();
		List<Category> categories = categoryRepository.findAll();
		model.addAttribute("categories", categories);

		List<Item> items = sortUtil.filterItems(sort, keyword, maxPrice, categoryId);

		model.addAttribute("items", items);
		model.addAttribute("keyword", keyword);
		model.addAttribute("maxPrice", maxPrice);
		model.addAttribute("categoryId", categoryId);

		return "items";
	}

	@GetMapping("/items/add")
	public String create() {
		return "addItem";
	}

	@PostMapping("/items")
	public String store(
			@RequestParam Integer categoryId,
			@RequestParam String name,
			@RequestParam Integer price,
			Model model) {
		
		
		if(categoryId != null && !name.isEmpty() && price != null) {
			System.out.println("Item Not Null");
			Item item = new Item(categoryId, name, price);
			itemRepository.save(item);
		}
		
		return "redirect:/items";
	}
	
	@GetMapping("/items/{id}/edit")
	public String edit(
			@PathVariable Integer id,
			Model model
			) {
		
		Item item = itemRepository.findById(id).orElse(null);
		
		if (item != null) {
		model.addAttribute("item", item);
		}
		
		return "editItem";
	}
	
	@PostMapping("/items/{id}/update")
	public String update(
			@PathVariable Integer id,
			@RequestParam Integer categoryId,
			@RequestParam String name,
			@RequestParam Integer price,			
			Model model
			) {
		
		Item item = itemRepository.findById(id).orElse(null);
		
		if (item != null) {
		item.setId(id);
		item.setCategoryId(categoryId);
		item.setName(name);
		item.setPrice(price);
		itemRepository.save(item);
		}
		
		return "redirect:/items";
	}
	
	@PostMapping("/items/{id}/delete")
	public String delete(
			@PathVariable Integer id,	
			Model model
			) {
		
		Item item = itemRepository.findById(id).orElse(null);
		
		if (item != null) {
		itemRepository.deleteById(id);
		}
		
		return "redirect:/items";
	}

}
