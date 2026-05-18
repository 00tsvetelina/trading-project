package com.demo.trading_project.service;

import com.demo.trading_project.dto.UserDto;
import com.demo.trading_project.model.User;
import com.demo.trading_project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    ModelMapper modelMapper;

    public UserDto getUserById(Long id) {
        User user = userRepository.findUserById(id).orElseThrow(() -> new RuntimeException("User not found"));

        return modelMapper.map(user, UserDto.class);
    }
}
