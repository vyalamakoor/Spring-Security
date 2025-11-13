package com.amigo.Code_Security.serviceImpl;

import com.amigo.Code_Security.dto.UserDto;
import com.amigo.Code_Security.entity.User;
import com.amigo.Code_Security.repo.UserRepository;
import com.amigo.Code_Security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;


    @Override
    public User createUser(UserDto userDto) {

        boolean flag = false;

        List<User> userList = userRepository.findAll();

        if (userList != null) {
            for (User user : userList) {
                if (user.getName().equals(userDto.getName())) {
                    flag = true;
                    break;
                }
            }
        }

        if (flag) {
            throw new RuntimeException("User already exists");
        } else {
            userDto.setPassword(userDto.getPassword());
            User user = new User();
            user.setName(userDto.getName());
            user.setEmail(userDto.getEmail());
            user.setRole(userDto.getRole());
            user.setPassword(userDto.getPassword());
            userRepository.save(user);
            return user;
        }
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public boolean deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> updateUser(Long id, User user) {
        return userRepository.findById(id).map(existing -> {
            user.setId(id);
            return userRepository.save(user);
        });
    }
}
