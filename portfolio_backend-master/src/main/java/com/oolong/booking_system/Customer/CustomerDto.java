package com.oolong.booking_system.Customer;

import com.oolong.booking_system.config.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDto extends Dto {

    private String name;
    private String email;
    private String phoneNumber;
    private String description;
}
