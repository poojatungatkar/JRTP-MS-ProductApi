package com.example.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dto.ProductCategoryDto;
import com.example.entity.ProductCategory;
import com.example.mapper.ProductCategoryMapper;
import com.example.repo.ProductCategoryRepo;
import com.example.service.ProductCategoryService;

@Service
public class ProductCategoryServiceImpl implements ProductCategoryService
{

	@Autowired
	private ProductCategoryRepo categoryRepo;
	
	@Override
	public void saveProductCategory(ProductCategoryDto categoryDto) {
		ProductCategory category=new ProductCategory();
		BeanUtils.copyProperties(categoryDto, category);
		categoryRepo.save(category);
		
		
	}
	

}
