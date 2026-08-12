package com.gonnmerino.ecommerce_eav.services.strategies;

import com.gonnmerino.ecommerce_eav.dtos.AttributeFormDTO;
import com.gonnmerino.ecommerce_eav.models.Attribute;
import com.gonnmerino.ecommerce_eav.repositories.AttributeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("DECIMAL")
public class DecimalAttributeStrategy implements AttributeSaveStrategy {

  @Autowired
  private AttributeRepository attributeRepository;

  @Override
  public boolean stratType(String type) {
    return "DECIMAL".equals(type);
  }

  @Override
  public void saveAttribute(Long id, AttributeFormDTO dto) {
    if (dto.getName() == null || dto.getName().isBlank()) {
      throw new IllegalArgumentException("Coloca un nombre al atributo.");
    }

    Attribute attribute = (id != null) ? attributeRepository.findById(id).orElseThrow(() -> new RuntimeException("atributo no encontrado")): new Attribute();

    attribute.setValueType(Attribute.ValueType.DECIMAL);
    attribute.setName(dto.getName().trim());
    attribute.setUnitSymbol(dto.getUnitSymbol());

    attributeRepository.save(attribute);
  }
}