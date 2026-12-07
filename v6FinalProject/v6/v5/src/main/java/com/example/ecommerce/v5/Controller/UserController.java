package com.example.ecommerce.v5.Controller;


import com.example.ecommerce.v5.Dto.UserRequestDto;
import com.example.ecommerce.v5.Dto.UserResponseDto;
import com.example.ecommerce.v5.Model.User;
import com.example.ecommerce.v5.Service.UserService;
import com.example.ecommerce.v5.Service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;



//    @PostMapping
//    public ResponseEntity<User> createUser(
//            @RequestBody User user) {
//
//        User savedUser = userService.saveUser(user);
//
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(savedUser);
//    }

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(
            @RequestBody UserRequestDto dto) {

        UserResponseDto savedUser =
                userService.saveUser(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedUser);
    }






//
//
//    @GetMapping("/{id}")
//    public User getUser(@PathVariable Long id) {
//
//        Optional<User> user = userRepository.findById(id);
//
//        if(user.isPresent()) {
//            return user.get();
//        } else {
//            throw new RuntimeException("User not found");
//        }
//
//    }





//    @GetMapping("/{id}")
//    public User getUser(@PathVariable Long id) {
//        return userService.getUser(id);
//
//    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUser(
            @PathVariable Long id) {

        UserResponseDto user = userService.getUser(id);

        return ResponseEntity.ok(user);
    }











//    @PutMapping("/{id}")
//    public ResponseEntity<User> updateUser(
//            @PathVariable Long id,
//            @RequestBody User user) {
//
//        User updatedUser = userService.updateUser(id, user);
//
//        return ResponseEntity.ok(updatedUser);
//    }


    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(
            @PathVariable Long id,
            @RequestBody UserRequestDto dto) {

        UserResponseDto updatedUser =
                userService.updateUser(id, dto);

        return ResponseEntity.ok(updatedUser);
    }





    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return ResponseEntity.ok(
                "User with id " + id + " has been deleted successfully"
        );
    }













    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {

        List<UserResponseDto> users =
                userService.getAllUsers();

        return ResponseEntity.ok(users);
    }



}
