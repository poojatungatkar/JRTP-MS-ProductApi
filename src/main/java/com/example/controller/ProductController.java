package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.ProductCategoryDto;
import com.example.dto.ProductDto;
import com.example.response.ApiResponse;
import com.example.service.ProductService;

@RestController
@RequestMapping("/api/product")
@CrossOrigin
public class ProductController 
{
	@Autowired
	private ProductService productService;
	
	@PostMapping("/addProduct")
	public ResponseEntity<String> saveProduct(@RequestBody ProductDto dto)
	{
		productService.saveProduct(dto);
		return ResponseEntity.ok("product added sucessfully...");
	}
	@GetMapping("/allCategories")
	public ResponseEntity<ApiResponse<List<ProductCategoryDto>>> getAllCategories()
	{
		ApiResponse<List<ProductCategoryDto>> response= new ApiResponse<>();
		
		List<ProductCategoryDto> allCategories = productService.getAllCategories();
		
		if(!allCategories.isEmpty())
		{
			response.setData(allCategories);
			response.setMsg("categories fetch sucessfully...!");
			response.setStatus(200);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else
		{
			response.setData(null);
			response.setMsg("categories not found...!");
			response.setStatus(500);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	@GetMapping("/{categoryId}")
	public ResponseEntity<ApiResponse<List<ProductDto>>> getProductByCategoryId(@PathVariable(name="categoryId") Long categoryId)
	{
		ApiResponse<List<ProductDto>> response= new ApiResponse<>();
		
		List<ProductDto> productsList = productService.getProductsByCategoryId(categoryId);
		if(!productsList.isEmpty())
		{
			response.setData(productsList);
			response.setMsg("Fetch product By category Id is sucessfully..");
			response.setStatus(200);
			return new ResponseEntity<>(response,HttpStatus.OK);
		}
		else {
			response.setData(null);
			response.setMsg("not getting product from category");
			response.setStatus(500);
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/productName/{name}")
	public ResponseEntity<ApiResponse<List<ProductDto>>> getProductByProductName(@PathVariable(name="name") String name)
	{
		ApiResponse<List<ProductDto>> response=new ApiResponse<>();
		List<ProductDto> products = productService.findByProductName(name);
		if(!products.isEmpty())
		{
			response.setData(products);
			response.setMsg("product fetch sucessfully..");
			response.setStatus(200);
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			response.setData(null);
			response.setMsg("product not fetch sucessfully..");
			response.setStatus(500);
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/pro/{productId}")
	public ResponseEntity<ProductDto> findByProductId(@PathVariable(name="productId") Long productId)
	{
		ProductDto byProductId = productService.getByProductId(productId);
		return new ResponseEntity<ProductDto>(byProductId,HttpStatus.OK);
	}
}