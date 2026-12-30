package com.company.property_management.entity.Repository;
import com.company.property_management.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<UserEntity, Long> {

    Optional<UserEntity>  findByownerEmailAndPassword (String email, String password);
    Optional<UserEntity> findByOwnerEmail(String ownerEmail);
}
