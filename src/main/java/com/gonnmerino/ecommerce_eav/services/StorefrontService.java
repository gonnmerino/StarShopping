package com.gonnmerino.ecommerce_eav.services;

import com.gonnmerino.ecommerce_eav.models.ProductVariant;
import com.gonnmerino.ecommerce_eav.repositories.ProductVariantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class StorefrontService {

  @Autowired
  private ProductVariantRepository productVariantRepository;

  @Transactional(readOnly = true)
  public Page<ProductVariant> findFilteredVariants(
    Map<String, String> params,
    List<Long> attributeOptions,
    Pageable pageable) {

    Double minPrice = null;
    Double maxPrice = null;

    if (params != null) {
      if (params.containsKey("minPrice") && !params.get("minPrice").isBlank()) {
        try {
          minPrice = Double.parseDouble(params.get("minPrice"));
        } catch (NumberFormatException ignored) {
        }
      }
      if (params.containsKey("maxPrice") && !params.get("maxPrice").isBlank()) {
        try {
          maxPrice = Double.parseDouble(params.get("maxPrice"));
        } catch (NumberFormatException ignored) {
        }
      }
    }

    // Normalizar lista vacía a null
    List<Long> optionIds = (attributeOptions == null || attributeOptions.isEmpty()) ? null : attributeOptions;

    return productVariantRepository.findByFilters(minPrice, maxPrice, optionIds, pageable);
  }
}