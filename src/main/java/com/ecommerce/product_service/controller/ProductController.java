package com.ecommerce.product_service.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.pulsar.PulsarProperties.Producer;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.product_service.entity.Product;
import com.ecommerce.product_service.service.Productservice;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private Productservice productservice;

	@GetMapping("/getAll")
	public ResponseEntity<?> getAllProducts() {

		List all = productservice.GetAllProducts();
		return new ResponseEntity<>(all, HttpStatus.OK);
	}

	@GetMapping("/all")
	public List<Product> getAllProductswithNplusquery() {

		return productservice.getAllProductsWithReviews();
	}

	@PostMapping("/AddProduct")
	public ResponseEntity<Product> AddProduct(@Valid @RequestBody Product objProduct) {
		System.out.println("AddProduct");
		try {
			productservice.Addproducts(objProduct);

			return new ResponseEntity<>(objProduct, HttpStatus.CREATED);
		} catch (Exception ex) {
			ex.printStackTrace();
			return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
		}

	}

	@GetMapping("/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable long id) {
	
		 Product product =
		            productservice.Getprodustbyid(id);
		
		 return ResponseEntity.ok(product);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Product> UpdateProduct(@PathVariable long id, @RequestBody Product pobj) {

		try {
			Product product =
		            productservice.Getprodustbyid(id);
			if (product!= null) {
				pobj.setId(id);
				productservice.updateEntry(pobj);
				return new ResponseEntity<>(pobj, HttpStatus.OK);
			} else {
				return new ResponseEntity<>(pobj, HttpStatus.NOT_FOUND);
			}

		} catch (Exception ex) {
			ex.printStackTrace();
			return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
		}

	}
	@GetMapping("/price/{price}")
	public List<Product> getProductsAbovePrice(@PathVariable Double price) {

		return productservice.getProductsAbovePrice(price);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Product> DeleteProduct(@PathVariable long id) {

		try {
			Product product =
		            productservice.Getprodustbyid(id);
			if (product!=null) {

				productservice.Deleteproduct(id);
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			} else {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}

		} catch (Exception ex) {
			ex.printStackTrace();
			return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
		}

	}

	
}
