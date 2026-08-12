package com.gonnmerino.ecommerce_eav.repositories;

import com.gonnmerino.ecommerce_eav.models.ProductImage;
import com.gonnmerino.ecommerce_eav.models.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {
  List<ProductImage> findByProductVariantOrderByOrderImageAsc(ProductVariant variant);

  void deleteByProductVariant(ProductVariant variant);
}
