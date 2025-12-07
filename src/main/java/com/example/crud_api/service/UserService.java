package com.example.crud_api.service;


import com.example.crud_api.dto.UserRegisterRequestDTO;
import com.example.crud_api.dto.UserResponseDTO;
import com.example.crud_api.entity.User;
import com.example.crud_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

//    @Autowired
//    private UserRepository userRepository;
//

    private final UserRepository userRepository;


    // buat fungsi create
    public void createUser(UserRegisterRequestDTO request){

        // inisiasi object user
        User user = new User();
//        user.setFullName(request.getFullName());
//        user.setLastname(request.getLastname());
//        user.setAge(request.getAge());

        BeanUtils.copyProperties(request,user);

        // save user
        userRepository.save(user);

    }


    public List<UserResponseDTO> getAllUsers(){

        List<UserResponseDTO> userResponse = new ArrayList<>();

       List<User> users =  userRepository.findAll();
        for (int i = 0; i < users.size(); i++) {
            UserResponseDTO resp = new UserResponseDTO();
            BeanUtils.copyProperties(users.get(i),resp);
            userResponse.add(resp);
        }
        return userResponse;

//        List<UserResponseDTO> userResponse  = userRepository.findAll()
//                .stream().map(data-> {
//                                UserResponseDTO resp = new UserResponseDTO();
//                                BeanUtils.copyProperties(data,resp);
//                                return resp;
//                }).collect(Collectors.toList());;

//        return userResponse;
    }


    public ResponseEntity<UserResponseDTO> getUserById(Long id){
        Optional<User> userOpt =  userRepository.findById(id);
        if(userOpt.isPresent()){

            UserResponseDTO userResp = new UserResponseDTO();
            BeanUtils.copyProperties(userOpt.get(),userResp);

            return ResponseEntity.ok(userResp);
        }


        return ResponseEntity.notFound().build();
    }


    public ResponseEntity<List<UserResponseDTO>> getUserByQuery(String fullName){
        List<User> users =  userRepository.findByFullName(fullName);
        if(!users.isEmpty()){

            List<UserResponseDTO> userResponse =  users.stream().map(data-> {
                UserResponseDTO userResp = new UserResponseDTO();
                BeanUtils.copyProperties(data,userResp);
                return userResp;
            }).collect(Collectors.toList());


            return ResponseEntity.ok(userResponse);
        }


        return ResponseEntity.notFound().build();
    }

}
