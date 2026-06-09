package com.ecommerce.product_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ecommerce.product_service.entity.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product,Long>{

	 @Query("""
	            select p
	            from Product p
	            left join fetch p.reviews
	            """)
	    List<Product> findAllWithReviews();
	 
	 @Query("""
		       select p
		       from Product p
		       where p.price > :price
		       """)
		List<Product> getProductsAbovePrice(
		        @Param("price") Double price);
}
