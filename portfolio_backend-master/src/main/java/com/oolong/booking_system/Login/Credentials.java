package com.oolong.booking_system.Login;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/*
        * Represents a User's login information
        * Mapped to "credentials table"
        * Stores auth data
        * password encrypted in service layer
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Credentials {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String userName;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Enumerated(EnumType.STRING)
    private Role role = Role.USER; // default role

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

}
