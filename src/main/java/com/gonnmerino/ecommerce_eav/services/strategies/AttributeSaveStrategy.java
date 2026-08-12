package com.gonnmerino.ecommerce_eav.services.strategies;

import com.gonnmerino.ecommerce_eav.dtos.AttributeFormDTO;

public interface AttributeSaveStrategy {

  void saveAttribute(Long id,AttributeFormDTO attributeFormDTO);

  boolean stratType(String type);
}
