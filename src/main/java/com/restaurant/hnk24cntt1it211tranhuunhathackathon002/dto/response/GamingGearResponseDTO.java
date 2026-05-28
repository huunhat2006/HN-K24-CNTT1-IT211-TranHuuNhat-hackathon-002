package com.restaurant.hnk24cntt1it211tranhuunhathackathon002.dto.response;

import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.entity.type;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GamingGearResponseDTO {
    private Long id;
    private String productName;
    private String serialCode;
    private Double price;
    private type type;
    private boolean deleted;
}