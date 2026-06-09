package com.ecommerce.product_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.product_service.entity.*;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

}
