package com.company.property_management.service.implementation;
import com.company.property_management.converter.PropertyConverter;
import com.company.property_management.entity.PropertyEntity;
import com.company.property_management.entity.Repository.PropertyRepository;
import com.company.property_management.service.PropertyService;
import com.company.property_management.dto.PropertyDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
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
        List<PropertyEntity> listofAllProperties = (List<PropertyEntity>) propertyRepository.findAll();
        List<PropertyDTO> holderList = new ArrayList<>();
        for (PropertyEntity pe : listofAllProperties){
            PropertyDTO dto = propertyConverter.convertEntitytoDTO(pe);
            holderList.add(dto);
        }

        return holderList;
    }

    @Override
    public PropertyDTO updateProperty(PropertyDTO param, Long propertyId) { // from here
        Optional<PropertyEntity> optionalPropertyEntity = propertyRepository.findById(propertyId);
        PropertyDTO dto =null;
        if (optionalPropertyEntity.isPresent()){
            PropertyEntity pe = optionalPropertyEntity.get(); // overwrite the data from the param argument
            pe.setTitle(param.getTitle());
            pe.setAddress(param.getAddress());
            pe.setOwnerEmail(param.getOwnerEmail());
            pe.setPrice(param.getPrice());
            pe.setDescription(param.getDescription());
            pe.setOwnerName(param.getOwnerName());
            dto = propertyConverter.convertEntitytoDTO(pe);
            propertyRepository.save(pe); // saving the new data
        }

        return dto;
    }

    @Override
    public PropertyDTO updatePropertyDescription(PropertyDTO propertyDTO, Long propId) {
        Optional<PropertyEntity> optionalPropertyEntity = propertyRepository.findById(propId);
        PropertyDTO dto = null;

        if (optionalPropertyEntity.isPresent()){
            PropertyEntity pe = optionalPropertyEntity.get();
            pe.setDescription(propertyDTO.getDescription());
            dto = propertyConverter.convertEntitytoDTO(pe);
            propertyRepository.save(pe);
        }

        return dto;
    }

    @Override
    public PropertyDTO updatePropertyPrice(PropertyDTO propertyDTO, Long propId) {
        Optional<PropertyEntity> optionalPropertyEntity = propertyRepository.findById(propId);
        PropertyDTO dto = null;

        if (optionalPropertyEntity.isPresent()){
            PropertyEntity pe = optionalPropertyEntity.get();
            pe.setPrice(propertyDTO.getPrice());
            dto = propertyConverter.convertEntitytoDTO(pe);
            propertyRepository.save(pe);
        }

        return dto;
    }

    @Override
    public void deleteProperty(Long propId) {
        propertyRepository.deleteById(propId);
    }
}
