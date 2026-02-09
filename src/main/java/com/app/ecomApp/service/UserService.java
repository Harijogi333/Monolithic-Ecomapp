package com.app.ecomApp.service;

import com.app.ecomApp.repository.UserRepository;
import com.app.ecomApp.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> fetchAllUsers()
    {
        return userRepository.findAll();
    }

    public User addUser(User user)
    {
        User savedUser=userRepository.save(user);
        return savedUser;
    }


    public Optional<User> fetchUser(long id) {
        return userRepository.findById(id);
    }

    public boolean updateUser(long id,User updatedUser)
    {
        return userRepository.findById(id)
                .map(user->
                        {
                            user.setFirstName(updatedUser.getFirstName());
                            user.setLastName(updatedUser.getLastName());
                            userRepository.save(user);
                            return true;
                        }).orElse(false);
    }



}
