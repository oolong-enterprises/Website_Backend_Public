package com.oolong.booking_system.Login;

import com.oolong.booking_system.config.UserAuthenticationProvider;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


/*
        * Login related endpoints
        * creates http only cookie to handle user auth on frontend
        * password encryption on service layer
 */

@RestController
@RequestMapping("/v1")
@CrossOrigin(origins = "https://portfolio-seemar.netlify.app", allowCredentials = "true")
public class LoginController {

    private final LoginService loginService;
    private final UserAuthenticationProvider userAuthenticationProvider;


    public LoginController(LoginService loginService, UserAuthenticationProvider userAuthenticationProvider) {
        this.loginService = loginService;
        this.userAuthenticationProvider = userAuthenticationProvider;
    }


    // SIGN IN
    @PostMapping("/signIn")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO loginRequest) {
        Map<String, Object> responseBody = new HashMap<>();

        try {
            // basic username check
            if (loginRequest.getUserName() == null || loginRequest.getUserName().isEmpty()) {
                responseBody.put("success", false);
                responseBody.put("message", "Invalid username");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(responseBody);
            }

            // basic password check
            if (loginRequest.getPassword() == null || loginRequest.getPassword().isEmpty()) {
                responseBody.put("success", false);
                responseBody.put("message", "Invalid password");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(responseBody);
            }

            // authenticate user
            UserDto user = loginService.authenticate(loginRequest);

            Map<String, Object> claims = new HashMap<>();
            claims.put("userName", user.getUserName());
            claims.put("role", user.getRole().name());

            String token = userAuthenticationProvider.createToken(claims);

            ResponseCookie cookie = ResponseCookie.from("auth_token", token)
                    .httpOnly(true)
                    .secure(true)
                    .path("/")
                    .sameSite("None")
                    .maxAge(24 * 60 * 60)
                    .build();

            responseBody.put("success", true);
            responseBody.put("userName", user.getUserName());
            responseBody.put("role", user.getRole().name());

            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .body(responseBody);

        } catch (EntityNotFoundException e) {
            responseBody.put("success", false);
            responseBody.put("message", "User not found");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(responseBody);
        }
    }

    // SIGN UP
    @PostMapping("/signUp")
    public ResponseEntity<?> addLogin(@RequestBody Credentials newCredentials) {
        Map<String, Object> responseBody = new HashMap<>();

        if (newCredentials.getPassword() == null || newCredentials.getPassword().isEmpty()) {
            responseBody.put("success", false);
            responseBody.put("message", "Password cannot be empty");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseBody);
        }

        try {
            // force role to USER
            newCredentials.setRole(Role.USER);
            Credentials savedCredentials = loginService.addLogin(newCredentials);

            responseBody.put("success", true);
            responseBody.put("id", savedCredentials.getId());
            responseBody.put("message", "Login created");

            return ResponseEntity.status(HttpStatus.CREATED).body(responseBody);

        } catch (IllegalArgumentException e) {
            responseBody.put("success", false);
            responseBody.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(responseBody);
        }
    }

    //Deletes auth_token cookie
    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {

        ResponseCookie deleteCookie = ResponseCookie.from("auth_token", "")
                .httpOnly(true)
                .secure(true) //HTTPS
                .path("/")
                .maxAge(0)
                .sameSite("None")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, deleteCookie.toString())
                .build();

    }


    //Checks auth for secure paths on frontend
    @GetMapping("/checkAuth")
    public ResponseEntity<?> checkAuth(HttpServletRequest request) {
        String token = Arrays.stream(Optional.ofNullable(request.getCookies())
                        .orElse(new Cookie[0]))
                .filter(c -> "auth_token".equals(c.getName()))
                .map(Cookie::getValue)
                .findFirst()
                .orElse(null);

        Authentication auth = userAuthenticationProvider.validateToken(token);

        if (token != null && auth != null) {
            String role = auth.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .findFirst()
                    .orElse("USER");
            Map<String, String> body = new HashMap<>();
            //return granted role, string has to be fixed for frontend to recognize
            body.put("role", role.replace("ROLE_", ""));
            return ResponseEntity.ok(body);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    //deletes login info
    @DeleteMapping("/{loginId}")
    public ResponseEntity<?> deleteLogin(@PathVariable Long loginId) {
        try {
            loginService.deleteLogin(loginId);
            return ResponseEntity.noContent().build();
        }catch (EntityNotFoundException e){
            return ResponseEntity.ok("Login deleted successfully");
        }
    }


}
