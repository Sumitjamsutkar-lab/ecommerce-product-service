package com.ecommerce.product_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.product_service.entity.Product;
import com.ecommerce.product_service.repository.ProductRepository;

@Service
public class Productservice {
	
	@Autowired
	private ProductRepository  productRepository;

	public void Addproducts(Product objProduct) {
		System.out.println("AddProduct in service");
		// TODO Auto-generated method stub
		productRepository.save(objProduct);
	}
	public void Deleteproduct(long pid) {
		// TODO Auto-generated method stub
		productRepository.deleteById(pid);
	
	}
	public List GetAllProducts() {
		// TODO Auto-generated method stub
		return productRepository.findAll() ;
	}

	public Product Getprodustbyid(long id) {

	    return productRepository.findById(id)
	            .orElseThrow(
	                    () -> new RuntimeException(
	                            "Product Not Found"));
	}

	public void updateEntry(Product pobj) {
		// TODO Auto-generated method stub
		productRepository.save(pobj);
	}

	public List<Product> getAllProductsWithReviews() {

	    return productRepository.findAllWithReviews();
	}
	
	public List<Product> getProductsAbovePrice(
	        Double price) {

	    return productRepository
	            .getProductsAbovePrice(price);
	}
	
}
