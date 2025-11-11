package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.ProductCategoryDto;
import com.example.entity.Product;
import com.example.entity.ProductCategory;
import com.example.response.ApiResponse;
import com.example.service.ProductCategoryService;

import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/api/productCategory")
public class ProductCategoryController {
	@Autowired
	private ProductCategoryService categoryService;

	@PostMapping("/addCategory")
	public ResponseEntity<String> saveProductCategory(@RequestBody ProductCategoryDto categoryDto) {
		categoryService.saveProductCategory(categoryDto);
		return ResponseEntity.ok("category added sucessfully...");
	}

}
