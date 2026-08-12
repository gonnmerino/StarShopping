package com.gonnmerino.ecommerce_eav.services;

import com.gonnmerino.ecommerce_eav.models.Category;
import com.gonnmerino.ecommerce_eav.models.ProductVariant;
import org.springframework.stereotype.Service;

import com.gonnmerino.ecommerce_eav.repositories.ProductVariantRepository;

import java.util.List;

@Service
public class ProductVariantService {

  private final ProductVariantRepository repository;

  public ProductVariantService(ProductVariantRepository repository) {
    this.repository = repository;
  }

  public ProductVariant create(ProductVariant productVariant) {
    return repository.save(productVariant);
  }

  public void delete(Long id) {
      repository.deleteById(id);
  }

  public List<ProductVariant> findAll() {
      return repository.findAll();
  }

  public ProductVariant findById(Long id) {
      return repository.findById(id).orElseThrow(() -> new RuntimeException("Product Variant not found"));
  }

  public ProductVariant update(ProductVariant productVariant) { // Es lo msmo que el create lo dejo asi pra que quede mas expresivo
      return repository.save(productVariant);
  }
}
