package com.gonnmerino.ecommerce_eav.repositories;

import com.gonnmerino.ecommerce_eav.models.Product;
import com.gonnmerino.ecommerce_eav.models.ProductAttribute;
import com.gonnmerino.ecommerce_eav.models.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductAttributeRepository extends JpaRepository <ProductAttribute, Long>{
  List<ProductAttribute> findByProduct(Product product);

  List<ProductAttribute> findByProductVariant(ProductVariant variant);

  void deleteByProduct(Product product);

  void deleteByProductVariant(ProductVariant variant);
}
