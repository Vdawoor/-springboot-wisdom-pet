package com.example.wisdompet.web.modals;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@JsonIgnoreProperties
@AllArgsConstructor
public class Vendor {
    private Long vendorId;
    private String name;
    private String contact;
    private String email;
    private String phoneNumber;
    private String address;
}
