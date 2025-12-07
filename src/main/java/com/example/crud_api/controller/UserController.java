package com.example.crud_api.controller;


import com.example.crud_api.dto.UserRegisterRequestDTO;
import com.example.crud_api.dto.UserResponseDTO;
import com.example.crud_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {


    private final UserService userService;


    @PostMapping("/create")
    public void createUser(@RequestBody UserRegisterRequestDTO request){
        userService.createUser(request);
    }


    @GetMapping
    public List<UserResponseDTO> getAllUsers(){
      return   userService.getAllUsers();
    }


    @GetMapping("{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable("id") Long id){
       return userService.getUserById(id);
    }


    @GetMapping("/query")
    public ResponseEntity<List<UserResponseDTO>> getByUsername(@RequestParam("fullName") String fullName){
        return userService.getUserByQuery(fullName);
    }
}
