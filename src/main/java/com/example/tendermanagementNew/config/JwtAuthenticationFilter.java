package com.example.tendermanagementNew.config;

import com.example.tendermanagementNew.service.LoginServices;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Autowired
    private LoginServices loginServices;
    @Autowired
    JwtUtility jwtUtility;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
      String authHeader = request.getHeader("Authorization");
      String token = null;
      String userName = null;
      if(authHeader!=null && !authHeader.trim().isEmpty() && authHeader.startsWith("Bearer ")){
          token = authHeader.substring(7);
          userName = jwtUtility.getUser(token);
      }

      if(userName!=null && SecurityContextHolder.getContext().getAuthentication()==null){
          try{
              UserDetails userDetails = loginServices.loadUserByUsername(userName);
              if(jwtUtility.validateToken(token , userDetails)){
                  UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userDetails.getUsername() , null , userDetails.getAuthorities());
                  usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                  SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
              }
          }catch (Exception e){
              e.printStackTrace();
          }
      }
      filterChain.doFilter(request , response);
    }
}
