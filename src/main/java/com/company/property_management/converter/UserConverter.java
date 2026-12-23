package com.company.property_management.converter;

import com.company.property_management.dto.UserDTO;
import com.company.property_management.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserConverter {

    public UserEntity convertDTOtoEntity(UserDTO param){
        UserEntity userEntity = new UserEntity();
        userEntity.setOwnerName(param.getOwnerName());
        userEntity.setOwnerEmail(param.getOwnerEmail());
        userEntity.setPassword(param.getPassword());
        userEntity.setPhone(param.getPhone());
        return userEntity;
    }


    public UserDTO convertEntitytoDTO(UserEntity param){
        UserDTO userDTO = new UserDTO();
        userDTO.setOwnerName(param.getOwnerName());
        userDTO.setOwnerEmail(param.getOwnerEmail());
        userDTO.setPassword(param.getPassword());
        userDTO.setPhone(param.getPhone());
        return userDTO;
    }
}
