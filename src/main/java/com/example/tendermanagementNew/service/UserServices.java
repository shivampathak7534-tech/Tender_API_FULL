package com.example.tendermanagementNew.service;

import com.example.tendermanagementNew.models.UserModel;
import com.example.tendermanagementNew.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserServices {
    @Autowired
    private UserRepository userRepository;

    public UserModel getUserByEmail(String email){
        UserModel userModel = userRepository.findByEmail(email);
        if(userModel==null){
            throw new UsernameNotFoundException("Invalid UserEmail please Try with Correct email");
        }else{
            return userModel;
        }
    }
}
