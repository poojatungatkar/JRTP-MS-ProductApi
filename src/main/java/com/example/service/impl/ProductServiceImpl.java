package com.example.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dto.ProductCategoryDto;
import com.example.dto.ProductDto;
import com.example.entity.Product;
import com.example.entity.ProductCategory;
import com.example.mapper.ProductCategoryMapper;
import com.example.mapper.ProductMapper;
import com.example.repo.ProductCategoryRepo;
import com.example.repo.ProductRepo;
import com.example.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
	@Autowired
	private ProductRepo productRepo;
	
	@Autowired
	private ProductCategoryRepo categoryRepo;
	
	@Override
	public void saveProduct(ProductDto productDto) {
		Product product = new Product();
		BeanUtils.copyProperties(productDto, product);
		productRepo.save(product);
	}
	
	@Override
	public List<ProductCategoryDto> getAllCategories()
	{
		return categoryRepo.findAll()
				.stream()
				.map(ProductCategoryMapper::convertToDto)
				.collect(Collectors.toList());
	}


	@Override
	public List<ProductDto> getProductsByCategoryId(Long categoryId) {
		return productRepo.findByCategoryCategoryId(categoryId)
							.stream()
							.map(ProductMapper::convertToProductDto)
							.collect(Collectors.toList());
	}

	@Override
	public List<ProductDto> findByProductName(String name) {
		return productRepo.findByNameContaining(name)
							.stream()
							.map(ProductMapper::convertToProductDto)
							.collect(Collectors.toList());

	}

	@Override
	public ProductDto getByProductId(Long productId) {

		return productRepo.findById(productId)
							.map(ProductMapper::convertToProductDto)
							.orElse(null);
	}

	
}
