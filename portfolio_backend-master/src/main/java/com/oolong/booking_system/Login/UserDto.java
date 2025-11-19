package com.oolong.booking_system.Login;

import com.oolong.booking_system.config.Dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


/*
        * Represents a User
        * data object for login output
        * parsed from LoginRequestDto to remove passwords
 */
@AllArgsConstructor
@Getter
@Setter
public class UserDto extends Dto {
    private Long id;
    private String userName;
    private Role role;
}
