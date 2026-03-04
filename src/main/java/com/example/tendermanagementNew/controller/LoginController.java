package com.example.tendermanagementNew.controller;

import com.example.tendermanagementNew.ErrorBean.CustomException;
import com.example.tendermanagementNew.config.JwtUtility;
import com.example.tendermanagementNew.dto.LoginDto;
import com.example.tendermanagementNew.service.LoginServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class LoginController {
    @GetMapping("/welcome")
    public ResponseEntity<Object> getWelcomeMsg(){
        String name = "Ishank pathak";
        return ResponseEntity.ok(name);
    }

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtility jwtUtility;

    @Autowired
    LoginServices loginServices;

    @PostMapping("/login")
    public ResponseEntity<Object> getLoginDetails(@RequestBody LoginDto loginDto) throws Exception{
        if(loginDto.getEmail()==null || loginDto.getPassword()==null || loginDto.getEmail().isEmpty()){
            throw new CustomException(HttpStatus.BAD_REQUEST , "Credentials Empty");
        }
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDto.getEmail() , loginDto.getPassword()));
            UserDetails userDetails = loginServices.loadUserByUsername(loginDto.getEmail());
            String token = jwtUtility.generateKey(userDetails);
            Map<String , Object> response = new HashMap<>();
            response.put("jwt" , token);
            response.put("status" , HttpStatus.OK.value());
            return ResponseEntity.ok(response);
        }catch (BadCredentialsException | UsernameNotFoundException e){
            throw new CustomException(HttpStatus.BAD_REQUEST , "BadCredentials");
        }
    }
}
