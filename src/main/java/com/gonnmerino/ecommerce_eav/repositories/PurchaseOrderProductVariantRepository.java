package com.gonnmerino.ecommerce_eav.repositories;

import com.gonnmerino.ecommerce_eav.models.PurchaseOrderProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseOrderProductVariantRepository extends JpaRepository<PurchaseOrderProductVariant, Long> {

}
