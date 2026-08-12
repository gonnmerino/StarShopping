package com.gonnmerino.ecommerce_eav.repositories;

import com.gonnmerino.ecommerce_eav.models.Attribute;
import com.gonnmerino.ecommerce_eav.models.AttributeOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttributeOptionRepository extends JpaRepository<AttributeOption, Long> {

  List<AttributeOption> findByAttribute(Attribute attribute);
  List<AttributeOption> findByAttributeName(String attributeName);

  List<AttributeOption> findByAttributeId (Long attribute);
}
