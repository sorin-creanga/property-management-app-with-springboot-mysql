package com.company.property_management.service.implementation;

import com.company.property_management.Exception.BusinessException;
import com.company.property_management.Exception.ErrorModel;
import com.company.property_management.converter.UserConverter;
import com.company.property_management.dto.UserDTO;
import com.company.property_management.entity.Repository.UserRepository;
import com.company.property_management.entity.UserEntity;
import com.company.property_management.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Slf4j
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

        Optional<UserEntity> optionalUser = userRepository.findByOwnerEmail(param.getOwnerEmail());

        if (optionalUser.isPresent()){

            log.warn("This email is a duplicate: {} ", param.getOwnerEmail());
            List<ErrorModel> errorModelList = new ArrayList<>();
            ErrorModel errorModel = new ErrorModel();
            errorModel.setCode("Duplicate Email");
            errorModel.setMessage("Email already exists");
            errorModelList.add(errorModel);

            throw new BusinessException(errorModelList);
        }

        UserEntity userEntity = userConverter.convertDTOtoEntity(param);
        userEntity = userRepository.save(userEntity);
        param = userConverter.convertEntitytoDTO(userEntity);
        return param;
    }

    @Override
    public UserDTO login(String email, String password) throws BusinessException {
        UserDTO userDTO = null;
      Optional<UserEntity> optinalUserEntity = userRepository.findByownerEmailAndPassword(email, password);
       if (optinalUserEntity.isPresent()){
           userDTO = userConverter.convertEntitytoDTO(optinalUserEntity.get());
       }else{
           List<ErrorModel> errorModelList = new ArrayList<>();
           ErrorModel errorModel = new ErrorModel();
           errorModel.setCode("Invalid Login");
           errorModel.setMessage("Incorrect email or password");
           errorModelList.add(errorModel);

           throw new BusinessException(errorModelList);
       }
        return userDTO;
    }
}
