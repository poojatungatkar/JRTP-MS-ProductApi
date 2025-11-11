package com.example.mapper;

import org.modelmapper.ModelMapper;

import com.example.dto.ProductDto;
import com.example.entity.Product;

public class ProductMapper {
	public static ModelMapper mapper=new ModelMapper();
	
	public static ProductDto convertToProductDto(Product product)
	{
		return mapper.map(product, ProductDto.class);
	}
	
	public static Product convertToProduct(ProductDto dto)
	{
		return mapper.map(dto, Product.class);
	}
}
