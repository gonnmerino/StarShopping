package com.gonnmerino.ecommerce_eav.services;

import com.gonnmerino.ecommerce_eav.dtos.AttributeFormDTO;
import com.gonnmerino.ecommerce_eav.models.Attribute;
import com.gonnmerino.ecommerce_eav.repositories.AttributeRepository;
import com.gonnmerino.ecommerce_eav.services.strategies.AttributeSaveStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AttributeService {

  @Autowired
  private List<AttributeSaveStrategy> strategies;
  @Autowired
  private AttributeRepository attributeRepository;

  @Transactional
  public void saveOrUpdate(Long id, AttributeFormDTO attributeFormDTO) {
    AttributeSaveStrategy strategy = strategies.stream()
      .filter(s -> s.stratType(attributeFormDTO.getType()))
      .findFirst()
      .orElseThrow(() -> new RuntimeException("Estrategia no encontrada para el tipo: " + attributeFormDTO.getType()));

    strategy.saveAttribute(id, attributeFormDTO);
  }

  @Transactional
  public void delete(Long id) {
    Attribute attribute = attributeRepository.findById(id).orElseThrow(() -> new RuntimeException("Id de caracteristica no encontrada"));
    attributeRepository.delete(attribute);
  }
}