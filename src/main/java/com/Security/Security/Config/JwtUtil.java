package com.Security.Security.Config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Date;
import java.util.stream.Collectors;

@Component
public class JwtUtil {
@Value("${app.jwt.secret}")
     private String secretkey;
@Value("${app.jwt.expiration}")
private long expiry;

public String generateToken(String username, Collection<? extends GrantedAuthority> authorites){

            return Jwts.builder()
                    .setSubject(username)
                    .claim("roles",authorites.stream()
                            .map(GrantedAuthority::getAuthority)
                            .collect(Collectors.toList()))// payload: user identifier
                    .setIssuedAt(new Date()) // current time
                    .setExpiration(new Date(System.currentTimeMillis() + expiry)) // expiry
                    .signWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretkey)),SignatureAlgorithm.HS256) // signing algorithm + secret
                    .compact();
}

public String extractToken(String token){
    return Jwts.parserBuilder()
            .setSigningKey(Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretkey)))
            .build()
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
}

public Boolean isValidToken(String token){
    try {
        Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretkey)))
                .build()
                .parseClaimsJws(token);
        return true;
    }
        catch(Exception e){
            return false;
        }
    }
}


