package com.oolong.booking_system.config;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpHeaders;


/*
        * Custom filter that checks JWT tokens in cookies
        * authenticates user with valid token
 */
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final UserAuthenticationProvider userAuthenticationProvider;

    public JwtAuthFilter(UserAuthenticationProvider userAuthenticationProvider) {
        this.userAuthenticationProvider = userAuthenticationProvider;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        //WHITE LIST LOGIC
        String path = request.getRequestURI();
        List<String> whitelist = List.of("/v1/signIn", "/v1/signUp", "/v1/logout");

        String token = resolveTokenFromCookie(request);

        if (token != null &&
                SecurityContextHolder.getContext().getAuthentication() == null){
            try {
                SecurityContextHolder.getContext().setAuthentication(
                        userAuthenticationProvider.validateToken(token)
                );
            } catch (ExpiredJwtException e) {
                // expired token: clear context but don’t throw for whitelisted endpoints
                SecurityContextHolder.clearContext();
                if (!whitelist.contains(path)) {
                    throw e; // only block non-whitelisted paths
                }
            } catch (RuntimeException e) {
                SecurityContextHolder.clearContext();
                throw e; // block all other invalid tokens
            }
        }
        filterChain.doFilter(request, response);
    }

    private String resolveTokenFromCookie(HttpServletRequest request) {
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if ("auth_token".equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }
        return null;
    }

}

