package com.example.ecommerce.v5.Service;

import com.example.ecommerce.v5.Dto.UserRequestDto;
import com.example.ecommerce.v5.Dto.UserResponseDto;
import com.example.ecommerce.v5.Model.User;

import java.util.List;

public interface UserService {

    UserResponseDto saveUser(UserRequestDto userRequestDto);

    UserResponseDto getUser(Long id);

    UserResponseDto updateUser(
            Long id,
            UserRequestDto userRequestDto
    );

    void deleteUser(Long id);

    List<UserResponseDto> getAllUsers();
}
