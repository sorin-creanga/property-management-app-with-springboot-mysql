package com.company.property_management.entity.Repository;
import com.company.property_management.entity.PropertyEntity;
import org.springframework.data.repository.CrudRepository;


public interface PropertyRepository extends CrudRepository<PropertyEntity, Long> {

}
