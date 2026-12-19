package com.company.property_management.service.implementation;
import com.company.property_management.converter.PropertyConverter;
import com.company.property_management.entity.PropertyEntity;
import com.company.property_management.entity.Repository.PropertyRepository;
import com.company.property_management.service.PropertyService;
import com.company.property_management.dto.PropertyDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
// factory designs patterns



@Service // singleton instance; could use @Component, @Repository. Singletons are more memory efficient.
public class PropertyServiceImplementation implements PropertyService {

    @Autowired //avoid null
    private PropertyRepository propertyRepository;

    @Autowired
    private PropertyConverter propertyConverter;

    @Override
    public PropertyDTO saveProperty(PropertyDTO param){//adapter design pattern // Structural
        PropertyEntity pe = propertyConverter.convertDTOtoEntity(param);
        pe = propertyRepository.save(pe);

        PropertyDTO dto = propertyConverter.convertEntitytoDTO(pe);
        return dto;
    }

    @Override
    public List<PropertyDTO> getAllProperties() {
        return List.of();
    }

}
