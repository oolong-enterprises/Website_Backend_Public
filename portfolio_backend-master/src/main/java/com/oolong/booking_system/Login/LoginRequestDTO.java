package com.oolong.booking_system.Login;


import com.oolong.booking_system.config.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


/*
        * Represents a LoginRequest
        * data object for login input
        * Use UserDto as output
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
public class LoginRequestDTO extends Dto {

    private String userName;
    private String password;

}
