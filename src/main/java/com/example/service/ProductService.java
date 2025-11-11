package com.example.service;

import java.util.List;
import java.util.Optional;

import com.example.dto.ProductCategoryDto;
import com.example.dto.ProductDto;
import com.example.entity.Product;

public interface ProductService {
	
	public void saveProduct(ProductDto productDto);
	
	//get all product categories for sidebar menu
	public List<ProductCategoryDto> getAllCategories();
	
	// for displaying products by categories
	public List<ProductDto> getProductsByCategoryId(Long categoryId);
	
	//search option
	public List<ProductDto> findByProductName(String name);
	
	public ProductDto getByProductId(Long productId);
	
	
}
