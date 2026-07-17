package com.example.wisdompet.web.modals;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor
@Setter
@Getter
@JsonIgnoreProperties
@AllArgsConstructor
public class Product {
    private long productId;
    private String name;
    private BigDecimal price;
    private long vendorId;
}
