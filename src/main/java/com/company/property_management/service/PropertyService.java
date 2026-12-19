package com.company.property_management.service;
import com.company.property_management.dto.PropertyDTO;

import java.util.List;

public interface PropertyService { 

    PropertyDTO saveProperty(PropertyDTO param);
    List<PropertyDTO> getAllProperties();
    PropertyDTO updateProperty(PropertyDTO param, Long propertyId);
    PropertyDTO updatePropertyDescription( PropertyDTO propertyDTO, Long propId); // possible update method for each table head
    PropertyDTO updatePropertyPrice(PropertyDTO propertyDTO, Long propId);
    void deleteProperty(Long propId);
}
