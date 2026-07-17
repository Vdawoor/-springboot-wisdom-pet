package com.example.wisdompet.data.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name="CUSTOMER")
@Data
@ToString
public class CustomerEntity {
    @Id
    @Column(name="CUSTOMER_ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    @Column(name="FIRST_NAME")
    private String firstName;

    @Column(name="LAST_NAME")
    private String lastName;

    @Column(name="email")
    private  String email;

    @Column(name="phone")
    private String phone;

    @Column(name="address")
    private String address;
}
