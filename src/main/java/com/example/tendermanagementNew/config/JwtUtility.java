package com.example.tendermanagementNew.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Component
public class JwtUtility {
    @Value("${jwt.secret}")
    private String secretKey;
    @Value("${jwt.token.validity}")
    private Long tokenValidity;

    private SecretKey getKey(){
        byte[] bytesArr = Decoders.BASE64.decode(secretKey);
        if (bytesArr.length<32){
            throw new IllegalArgumentException("Size of the secret key must be greater than 32");
        }
        return Keys.hmacShaKeyFor(bytesArr);
    }

    //generate key
    public String generateKey(UserDetails userDetails){
        Map<String , Object> claims = new HashMap<>();
        claims.put("roles" , userDetails.getAuthorities());

        return Jwts.builder().setClaims(claims).setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + tokenValidity))
                .signWith(getKey() , SignatureAlgorithm.HS256).compact();
    }

    public Claims extractAllClaims(final String token){
        return Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token).getPayload();
    }

    public String extractSubject(String token){
        Claims claims = extractAllClaims(token);
        String subject = claims.getSubject();
        return subject;
    }

    public Date extractExpiration(final String token){
        Claims claims = extractAllClaims(token);
        return claims.getExpiration();
    }

    @Autowired
    UserDetailsService userDetailsService;

    public String getUser(final String token){
        String email = extractSubject(token);
        return email;
    }

    public Boolean validateToken(final String token , UserDetails userDetails){
        Date date = extractExpiration(token);
        String subject = extractSubject(token);

        if(subject.equals(userDetails.getUsername())){
            Date expirationDate = extractExpiration(token);
            if(expirationDate.before(new Date())){
                throw new ExpiredJwtException(null , null , "Your token is Expired");
            }else{
                return true;
            }
        }else{
            throw new UsernameNotFoundException("Wrong Useremail");
        }
    }

    public String getUserFromContext(){
        return SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();
    }
}
