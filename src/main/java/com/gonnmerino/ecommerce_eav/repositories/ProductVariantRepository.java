package com.gonnmerino.ecommerce_eav.repositories;

import com.gonnmerino.ecommerce_eav.models.Product;
import com.gonnmerino.ecommerce_eav.models.ProductVariant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long>, JpaSpecificationExecutor<ProductVariant> {
  List<ProductVariant> findByProduct(Product product);

  List<ProductVariant> findByPublicationStatus(ProductVariant.PublicationStatus status);

  @Query("SELECT pv FROM ProductVariant pv JOIN FETCH pv.product WHERE pv.publicationStatus = :status")
  List<ProductVariant> findAllByPublicationStatusWithProduct(@Param("status") ProductVariant.PublicationStatus status);

  @Query(value = "SELECT DISTINCT v FROM ProductVariant v " +
    "LEFT JOIN FETCH v.productsImages pi " +
    "LEFT JOIN FETCH pi.image " +
    "LEFT JOIN FETCH v.product",
    countQuery = "SELECT COUNT(v) FROM ProductVariant v")
  Page<ProductVariant> findAllWithImagesAndProduct(Pageable pageable);
  @Override
  @EntityGraph(attributePaths = {"productsImages", "productsImages.image", "product"})
  Page<ProductVariant> findAll(Pageable pageable);

  @Query(value = "SELECT DISTINCT v FROM ProductVariant v " +
    "LEFT JOIN v.productsAttributes pattr " +
    "LEFT JOIN pattr.attributeOption ao " +
    "LEFT JOIN FETCH v.productsImages pi " +
    "LEFT JOIN FETCH pi.image " +
    "LEFT JOIN FETCH v.product " +
    "WHERE (:minPrice IS NULL OR v.price >= :minPrice) " +
    "AND (:maxPrice IS NULL OR v.price <= :maxPrice) " +
    "AND (:#{#attributeOptions == null} = true OR ao.id IN :attributeOptions)",
    countQuery = "SELECT COUNT(DISTINCT v) FROM ProductVariant v " +
      "LEFT JOIN v.productsAttributes pattr " +
      "LEFT JOIN pattr.attributeOption ao " +
      "WHERE (:minPrice IS NULL OR v.price >= :minPrice) " +
      "AND (:maxPrice IS NULL OR v.price <= :maxPrice) " +
      "AND (:#{#attributeOptions == null} = true OR ao.id IN :attributeOptions)")
  Page<ProductVariant> findByFilters(
    @Param("minPrice") Double minPrice,
    @Param("maxPrice") Double maxPrice,
    @Param("attributeOptions") List<Long> attributeOptions,
    Pageable pageable
  );
}
