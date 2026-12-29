package com.company.property_management.service.implementation;

import com.company.property_management.converter.UserConverter;
import com.company.property_management.dto.UserDTO;
import com.company.property_management.entity.Repository.UserRepository;
import com.company.property_management.entity.UserEntity;
import com.company.property_management.service.UserService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserImplementation implements UserService {


    private final UserRepository userRepository;

    private final UserConverter userConverter;

    public UserImplementation(UserRepository userRepository, UserConverter userConverter){
        this.userConverter = userConverter;
        this.userRepository = userRepository;
    }

    @Override
    public UserDTO register(UserDTO param) {
        UserEntity userEntity = userConverter.convertDTOtoEntity(param);
        userEntity = userRepository.save(userEntity);
        param = userConverter.convertEntitytoDTO(userEntity);
        return param;
    }

    @Override
    public UserDTO login(String email, String password) {
        UserDTO userDTO = null;
      Optional<UserEntity> optinalUserEntity = userRepository.findByownerEmailAndPassword(email, password);
       if (optinalUserEntity.isPresent()){
           userDTO = userConverter.convertEntitytoDTO(optinalUserEntity.get());
       }
        return userDTO;
    }
}
