package com.example.dto;

import java.time.LocalDate;

import org.hibernate.annotations.UpdateTimestamp;

import com.example.entity.ProductCategory;

import lombok.Data;

@Data
public class ProductDto {
	
	private Long productId;
	private String name;
	private String description;
	private String title;
	private Double unitPrice;
	private String imageUrl;
	private boolean active;
	private int unitsInStock;
	private LocalDate dateCreated;
	private LocalDate lastUpdated;
	private ProductCategory category;
}
