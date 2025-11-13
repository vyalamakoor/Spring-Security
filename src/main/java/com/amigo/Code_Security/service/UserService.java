package com.amigo.Code_Security.service;

import com.amigo.Code_Security.dto.UserDto;
import com.amigo.Code_Security.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface UserService{
    public User createUser(UserDto userDto);

    public List<User> getAllUsers();

    public boolean deleteUser(Long id);

    public Optional<User> getUserById(Long id);

    public Optional<User> updateUser(Long id, User user);
}
