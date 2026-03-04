package com.example.tendermanagementNew.service;

import com.example.tendermanagementNew.models.UserModel;
import com.example.tendermanagementNew.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Service
public class LoginServices implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserModel userModel = userRepository.findByEmail(email);
        if(userModel == null){
            throw new UsernameNotFoundException("Invalid UserEmail Please try with Correct email");
        }
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String encodedPass = encoder.encode(userModel.getPassword());
        userModel.setPassword(encodedPass);
        return buildUserForAuthentication(userModel);
    }

    private UserDetails buildUserForAuthentication(UserModel userModel){
        List<SimpleGrantedAuthority> simpleGrantedAuthorities = Collections.singletonList(new SimpleGrantedAuthority(userModel.getRoleModel().getRolename()));
        return new User(userModel.getEmail() , userModel.getPassword() , simpleGrantedAuthorities);
    }
}
