package org.test.bai4.modal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Promotion {
    private Long id;
    private String code;
    private Integer discountPercent;
    private Boolean isActive;
}