package com.gonnmerino.ecommerce_eav.repositories;

import com.gonnmerino.ecommerce_eav.models.Product;
import com.gonnmerino.ecommerce_eav.models.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Long> {
  
  boolean existsByProductIdAndCategoryId(Long productId, Long categoryId);
  long countByCategoryId(Long categoryId);

  Optional<ProductCategory> findByProduct(Product product);

  void deleteByProduct(Product product);
}
