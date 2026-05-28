package com.restaurant.hnk24cntt1it211tranhuunhathackathon002.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "gaming_gear")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GamingGear {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productName;
    private String serialCode;
    private double price;
    private type type;
    private boolean deleted;
}
