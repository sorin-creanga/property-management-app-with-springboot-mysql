package com.company.property_management.service;
import com.company.property_management.dto.PropertyDTO;;import java.util.List;

public interface PropertyService { 

    PropertyDTO saveProperty(PropertyDTO param);
    List<PropertyDTO> getAllProperties();
    PropertyDTO updateProperty(PropertyDTO param, Long propertyId);
}
