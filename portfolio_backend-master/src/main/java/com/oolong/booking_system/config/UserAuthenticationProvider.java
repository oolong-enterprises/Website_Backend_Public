package com.oolong.booking_system.config;

import com.oolong.booking_system.Login.LoginService;
import com.oolong.booking_system.Login.UserDto;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

/*

        * Handles JWT logic
        * creates and authenticates tokens
        * tokens are passed to frontend with HTTP cookies
 */

@Component
public class UserAuthenticationProvider {

    @Value("${jwt.secret:secret-key}")
    private String secretKey;

    private final LoginService loginService;

    public UserAuthenticationProvider(LoginService loginService) {
        this.loginService = loginService;
    }

    private Key key;
    private JwtParser jwtParser;

    @PostConstruct
    protected void init() {
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
        key = Keys.hmacShaKeyFor(keyBytes);

        this.jwtParser = Jwts.parserBuilder()
                .setSigningKey(key)
                .build();
    }

    public String createToken(Map<String, Object> login) {

        Claims claims = Jwts.claims();
        claims.put("userName", login.get("userName"));
        claims.put("role", login.get("role")); // include role

        Date now = new Date();
        Date validity = new Date(now.getTime() + 1000 * 60 * 60); // 1 hour

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(login.get("userName").toString())
                .setIssuedAt(now)
                .setExpiration(validity)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public Authentication validateToken(String token) {
        Claims claims = jwtParser
                .parseClaimsJws(token)
                .getBody();

        String login = claims.getSubject();
        String role = claims.get("role", String.class); // extract role from JWT

        UserDto userDto = loginService.findByUserName(login);

        List<GrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority("ROLE_" + role)
        );

        return new UsernamePasswordAuthenticationToken(
                userDto,
                null,
                authorities
        );
    }

}
