package com.sample.demo.service;

import com.sample.demo.entity.User;
import com.sample.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository ;

    public User addUser(User user){
        return userRepository.save(user);
    }

    public User getUser(String id) {
        return userRepository.findById(id).orElse(null);
    }

    public User updateUser(User user,String id) {
        User existingUser=getUser(id);
        existingUser.setEmail(user.getEmail());
        existingUser.setName(user.getName());
        existingUser.setPhoneNumber(user.getPhoneNumber());

        userRepository.save(existingUser);
        return existingUser;

    }

    public String deleteUser(String id) {
        try {
            userRepository.deleteById(id);
            return "deleted succesfully";
        }
        catch (Exception e){
            return "failed to delete";
        }
    }
}
