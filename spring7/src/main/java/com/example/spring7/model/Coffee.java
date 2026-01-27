package com.example.spring7.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Coffee {
    private UUID id;
    private String drinkName;
    private BeansOrigin beansOrigin;
    private Integer altitude;
    private String roastType;
    private MilkType milkType;
    private BigDecimal price;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;


}
