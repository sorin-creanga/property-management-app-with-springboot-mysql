package com.company.property_management.Controller;



import com.company.property_management.dto.UserDTO;
import com.company.property_management.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RequestMapping("api/v1/user")
@RestController
@RequiredArgsConstructor
public class UserController {
    private final   UserService userService1;

    @PostMapping("/register") // post mapping endpoint
    public ResponseEntity<UserDTO> register(@RequestBody UserDTO userEntity) {
        userEntity = userService1.register(userEntity);
        return new ResponseEntity<>(userEntity, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<UserDTO> login(@RequestBody UserDTO userDTO){
        userDTO = userService1.login(userDTO.getOwnerEmail(),userDTO.getPassword());
        return new ResponseEntity<>(userDTO, HttpStatus.OK);
    }




}
