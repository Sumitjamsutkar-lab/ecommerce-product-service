package com.ecommerce.product_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.product_service.entity.Review;
import com.ecommerce.product_service.service.ReviewService;

@RestController
@RequestMapping("/products")
public class ReviewController {

	@Autowired
	private ReviewService reviewService;

	@PostMapping("/review/{productId}")
	public ResponseEntity<Review> addReview(@PathVariable Long productId, @RequestBody Review review) {
		System.out.println("want to add review");
		reviewService.addReview(productId, review);
		return new ResponseEntity<>(review, HttpStatus.CREATED);
	}
}
