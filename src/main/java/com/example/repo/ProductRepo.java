package com.example.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long>
{
	//get list of product by dategory Id
	public List<Product> findByCategoryCategoryId(Long categoryId);
	
	//get Product by product name
	public List<Product> findByNameContaining(String name);
}
