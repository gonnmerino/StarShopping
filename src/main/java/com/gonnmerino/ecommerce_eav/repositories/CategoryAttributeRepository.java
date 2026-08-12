package com.gonnmerino.ecommerce_eav.repositories;

import com.gonnmerino.ecommerce_eav.models.CategoryAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryAttributeRepository extends JpaRepository<CategoryAttribute, Long> {
}
