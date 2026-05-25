package org.test.bai4.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequest {
    @NotNull(message = "ID đơn hàng không được để trống")
    private Long orderId;

    @NotBlank(message = "Mã giảm giá áp dụng không được để trống")
    private String promoCode;
}
