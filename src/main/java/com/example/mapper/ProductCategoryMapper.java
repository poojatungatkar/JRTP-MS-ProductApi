package com.example.mapper;

import org.modelmapper.ModelMapper;

import com.example.dto.ProductCategoryDto;
import com.example.entity.ProductCategory;

public class ProductCategoryMapper {

	public static ModelMapper mapper=new ModelMapper();
	
	public static ProductCategoryDto convertToDto(ProductCategory category)
	{
		return mapper.map(category, ProductCategoryDto.class);
	}
	
	public ProductCategory convertToProdtctCategory(ProductCategoryDto categoryDto)
	{
		return mapper.map(categoryDto, ProductCategory.class);
	}
}
