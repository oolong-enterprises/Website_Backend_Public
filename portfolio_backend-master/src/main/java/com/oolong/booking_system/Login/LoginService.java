package com.oolong.booking_system.Login;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

/*
        * logic for login controller
        * handles auth of credentials, and CRUD for user credentials
        * search queries logic
        * encrypts passwords before storage
 */
@Service
public class LoginService {

    private final BCryptPasswordEncoder passwordEncoder;
    private final CredentialsRepository credentialsRepository;

    public LoginService(BCryptPasswordEncoder passwordEncoder,
                        CredentialsRepository credentialsRepository) {
        this.passwordEncoder = passwordEncoder;
        this.credentialsRepository = credentialsRepository;
    }

    public UserDto findByUserName(String userName) {
        Credentials user = credentialsRepository.findByUserName(userName)
                .orElseThrow(() ->
                        new EntityNotFoundException("Login not found"));

        //returns UserDto to not pass passwords as output
        return new UserDto(
                user.getId(),
                user.getUserName(),
                user.getRole()
        );
    }

    //handles password encryption
    public Credentials addLogin(Credentials credentials) {
        if (credentialsRepository.findByUserName(credentials.getUserName()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }
        credentials.setPassword(passwordEncoder.encode(credentials.getPassword()));
        credentials.setRole(Role.USER);
        return credentialsRepository.save(credentials);
    }

    //authenticates from userName and password matching
    public UserDto authenticate(LoginRequestDTO loginRequestDTO) {
        Credentials user = credentialsRepository.findByUserName(loginRequestDTO.getUserName())
                .orElseThrow(() -> new EntityNotFoundException("Invalid username or password"));

        if (!passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid username or password");
        }

        return new UserDto(
                user.getId(),
                user.getUserName(),
                user.getRole()
        );
    }


    @Transactional
    public Credentials updateLogin(Credentials updatedCredentials) {
        Credentials existing = credentialsRepository.findById(updatedCredentials.getId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (updatedCredentials.getPassword() != null) {
            existing.setPassword(passwordEncoder.encode(updatedCredentials.getPassword()));
        }
        if (updatedCredentials.getUserName() != null) {
            existing.setUserName(updatedCredentials.getUserName());
        }
        return credentialsRepository.save(existing);
    }


    public void deleteLogin(Long id) {
        credentialsRepository.deleteById(id);
    }
}
