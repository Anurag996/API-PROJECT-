package com.example.ecommerce.v5.Service;


import com.example.ecommerce.v5.Dto.UserRequestDto;
import com.example.ecommerce.v5.Dto.UserResponseDto;
import com.example.ecommerce.v5.Exception.UserNotFoundException;
import com.example.ecommerce.v5.Model.User;
import com.example.ecommerce.v5.Repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService{


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    private final EmailService emailService;
    public UserServiceImpl(EmailService emailService) {
        this.emailService = emailService;
    }




    @Override
    public UserResponseDto saveUser(UserRequestDto dto) {

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
//        user.setPassword(dto.getPassword());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        User savedUser = userRepository.save(user);

        emailService.sendWelcomeEmail(
                savedUser.getEmail(),
                savedUser.getName()
        );






        UserResponseDto response = new UserResponseDto();



        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());


        return response;
    }



    @Override
    public List<UserResponseDto> getAllUsers() {

        List<User> users = userRepository.findAll();

        return users.stream()
                .map(user -> {

                    UserResponseDto response =
                            new UserResponseDto();

                    response.setId(user.getId());
                    response.setName(user.getName());
                    response.setEmail(user.getEmail());

                    return response;

                })
                .collect(Collectors.toList());
    }



    @Override
    public UserResponseDto getUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id : " + id));

        UserResponseDto response = new UserResponseDto();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return response;
    }



    @Override
    public UserResponseDto updateUser(
            Long id,
            UserRequestDto dto) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id : " + id));

        existingUser.setName(dto.getName());
        existingUser.setEmail(dto.getEmail());
        existingUser.setPassword(dto.getPassword());

        User updatedUser = userRepository.save(existingUser);

        UserResponseDto response = new UserResponseDto();

        response.setId(updatedUser.getId());
        response.setName(updatedUser.getName());
        response.setEmail(updatedUser.getEmail());

        return response;
    }


    @Override
    public void deleteUser(Long id) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id : " + id));

        userRepository.delete(existingUser);
    }





}



