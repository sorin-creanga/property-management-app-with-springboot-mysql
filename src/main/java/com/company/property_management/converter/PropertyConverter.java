package com.company.property_management.converter;

import com.company.property_management.dto.PropertyDTO;
import com.company.property_management.entity.PropertyEntity;
import org.springframework.stereotype.Component;

@Component // property converter layer
public class PropertyConverter {

    public PropertyEntity convertDTOtoEntity(PropertyDTO param){
        PropertyEntity pe = new PropertyEntity();
        pe.setTitle(param.getTitle());
        pe.setAddress(param.getAddress());
        pe.setOwnerEmail(param.getOwnerEmail());
        pe.setPrice(param.getPrice());
        pe.setDescription(param.getDescription());
        pe.setOwnerName(param.getOwnerName());
        return pe;
    }

    public PropertyDTO convertEntitytoDTO (PropertyEntity param){
        PropertyDTO pd = new PropertyDTO();
        pd.setTitle(param.getTitle());
        pd.setAddress(param.getAddress());
        pd.setOwnerEmail(param.getOwnerEmail());
        pd.setPrice(param.getPrice());
        pd.setDescription(param.getDescription());
        pd.setOwnerName(param.getOwnerName());
        pd.setId(param.getId());
        return pd;
    }
}
