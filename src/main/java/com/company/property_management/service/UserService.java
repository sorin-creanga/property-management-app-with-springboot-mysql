package com.company.property_management.service;

import com.company.property_management.dto.UserDTO;

public interface UserService {

    UserDTO register(UserDTO param);
    UserDTO login(String email, String password);
}
