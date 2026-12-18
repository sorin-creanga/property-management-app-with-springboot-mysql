package com.company.property_management.service.implementation;
import com.company.property_management.service.PropertyService;
import com.company.property_management.dto.PropertyDTO;
import org.springframework.stereotype.Service;
// factory designs patterns



@Service // singleton instance; could use @Component, @Repository. Singletons are more memory efficient.
public class PropertyServiceImplementation implements PropertyService {

    @Override
    public PropertyDTO saveProperty(PropertyDTO param){
        return param;
    }

}
