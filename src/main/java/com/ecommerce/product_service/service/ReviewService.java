package com.ecommerce.product_service.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.product_service.entity.*;
import com.ecommerce.product_service.repository.*;
@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ProductRepository productRepository;

    public Review addReview(
            Long productId,
            Review review) {
    	System.out.println("want to add review in service");
        Product product =
                productRepository.findById(productId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Product Not Found"));

        review.setProduct(product);
        System.out.println("want to add review in service setProduct");
        return reviewRepository.save(review);
    }
}
