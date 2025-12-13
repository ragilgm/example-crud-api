package com.example.crud_api.service;


import com.example.crud_api.dto.UserRegisterRequestDTO;
import com.example.crud_api.dto.UserResponseDTO;
import com.example.crud_api.dto.UserUpdateRequestDTO;
import com.example.crud_api.dto.UserUpdateStatusRequestDTO;
import com.example.crud_api.entity.User;
import com.example.crud_api.exception.custom.NotFoundException;
import com.example.crud_api.exception.custom.ValidationException;
import com.example.crud_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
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

        try {
            Integer bagi = 10/0;
        }catch (Exception e){
            throw new ValidationException("api ini sedang dalam perbaikan");
        }

//
//
//        List<UserResponseDTO> userResponse = new ArrayList<>();
//
//       List<User> users =  userRepository.findByIsDelFalse();
//        for (int i = 0; i < users.size(); i++) {
//            UserResponseDTO resp = new UserResponseDTO();
//            BeanUtils.copyProperties(users.get(i),resp);
//            userResponse.add(resp);
//        }
//        return userResponse;

//        List<UserResponseDTO> userResponse  = userRepository.findAll()
//                .stream().map(data-> {
//                                UserResponseDTO resp = new UserResponseDTO();
//                                BeanUtils.copyProperties(data,resp);
//                                return resp;
//                }).collect(Collectors.toList());;

//        return userResponse;
        return null;
    }


    public ResponseEntity<UserResponseDTO> getUserById(Long id){
        Optional<User> userOpt =  userRepository.findByIdAndIsDelFalse(id);
        if(userOpt.isPresent()){

            UserResponseDTO userResp = new UserResponseDTO();
            BeanUtils.copyProperties(userOpt.get(),userResp);

            return ResponseEntity.ok(userResp);
        }


//        return ResponseEntity.notFound().build();
        throw new NotFoundException("data tidak di temukan");
    }


    public ResponseEntity<List<UserResponseDTO>> getUserByQuery(String fullName){
        List<User> users =  userRepository.findByFullNameAndIsDelFalse(fullName);
        if(!users.isEmpty()){

            List<UserResponseDTO> userResponse =  users.stream().map(data-> {
                UserResponseDTO userResp = new UserResponseDTO();
                BeanUtils.copyProperties(data,userResp);
                return userResp;
            }).collect(Collectors.toList());




            return ResponseEntity.ok(userResponse);
        }


        throw new NotFoundException("data tidak di temukan");
    }

    public void updateUser(Long id,UserUpdateRequestDTO request){
        if(Objects.isNull(id)){
            return;
        }

        // mencari data user nya terlebih dulu
        User user = userRepository.findByIdAndIsDelFalse(id).orElseThrow(()-> new NotFoundException("data user tidak di temukan"));
        user.setFullName(request.getFullName());
        user.setLastname(request.getLastname());
        user.setAge(request.getAge());
        // update data user
        userRepository.save(user);

    }


    public void updateStatusUser(Long id, UserUpdateStatusRequestDTO request){
        if(Objects.isNull(id)){
            throw new ValidationException("data tidak boleh kosong");
        }

        // mencari data user nya terlebih dulu
        User user = userRepository.findByIdAndIsDelFalse(id).orElseThrow(()-> new NotFoundException("data user tidak di temukan"));
        user.setStatus(request.getStatus());
        // update data user
        userRepository.save(user);
    }

    public void deleteUser(Long id){
        // mencari data user nya terlebih dulu
        // update data user
        // untuk menghapus data
//         userRepository.findByIdAndIsDelFalse(id).ifPresent(userRepository::delete);
        // mencari data user nya terlebih dulu
        // hapus data dengan flag
        User user = userRepository.findByIdAndIsDelFalse(id).orElseThrow(()-> new NotFoundException("data user is not found"));
        user.setIsDel(Boolean.TRUE);
        userRepository.save(user);
    }
}
