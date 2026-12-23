package com.company.property_management.entity.Repository;
import com.company.property_management.entity.PropertyEntity;
import com.company.property_management.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<UserEntity, Long> {

}
