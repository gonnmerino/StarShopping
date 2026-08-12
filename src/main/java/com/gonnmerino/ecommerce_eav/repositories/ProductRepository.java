package com.gonnmerino.ecommerce_eav.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.gonnmerino.ecommerce_eav.models.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByName(String name);
    List<Product> findByPublicationStatus(Product.PublicationStatus status);

    @EntityGraph(attributePaths = {
      "variants.productsAttributes.attribute",
      "variants.productsAttributes.attributeOption",
      "variants.productsImages.image"
    })
    @Query("SELECT DISTINCT p FROM Product p " +
      "LEFT JOIN FETCH p.productsCategories pc " +
      "LEFT JOIN FETCH pc.category c " +
      "LEFT JOIN FETCH p.productsImage pi " +
      "LEFT JOIN FETCH p.attributes a " +
      "LEFT JOIN FETCH p.variants v " +
      "WHERE p.publicationStatus IN ('PUBLISHED', 'DRAFT')" +
      " AND (v IS NULL OR v.publicationStatus IN ('PUBLISHED', 'DRAFT'))")
    Page<Product> findComplete(Pageable pageable);

    @Query("SELECT DISTINCT p FROM Product p " +
      "LEFT JOIN FETCH p.variants v " +
      "LEFT JOIN FETCH v.productsImages pi " +
      "LEFT JOIN FETCH pi.image i " +
      "WHERE v.publicationStatus = com.gonnmerino.ecommerce_eav.models.ProductVariant.PublicationStatus.PUBLISHED " +
      "ORDER BY p.id DESC")
    List<Product> findAllWithVariantsAndImages();


}
