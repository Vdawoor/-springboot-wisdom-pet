package com.example.wisdompet.web.modals;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Customer {

    public Long customerId;
    public String firstName;
    public String lastname;
    public String email;
    public String phoneNumber;
    public String address;

}
