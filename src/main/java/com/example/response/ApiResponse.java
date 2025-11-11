package com.example.response;

import lombok.Data;

@Data
<<<<<<< HEAD
public class ApiResponse<T> {

	private String msg;
	private Integer status;
=======
public class ApiResponse<T> 
{
	private Integer status;
	private String msg;
	//T meance any type of data 
>>>>>>> 6a52016 (product api done)
	private T data;
}
