package com.restaurant.hnk24cntt1it211tranhuunhathackathon002.dto.request;

import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.entity.type;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GamingGearRequestDTO {
    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String productName;

    @NotBlank(message = "Mã sản phẩm không được để trống")
    private String serialCode;

    @NotNull(message = "Giá sản phẩm không được để trống")
    @Positive(message = "Giá sản phẩm phải lớn hơn 0")
    private Double price;

    @NotNull(message = "Loại thiết bị không được để trống")
    private type type;
}