package com.oolong.booking_system.Customer;
import com.oolong.booking_system.config.Dto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/*
        * Represents a customer
        * Stores info from input form on frontend
        * Mapped to 'Customer' table
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Customer{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phoneNumber;
    private String description;

    public CustomerDto toDto(){
        return new CustomerDto(
                name,
                email,
                phoneNumber,
                description
        );

    }

}
