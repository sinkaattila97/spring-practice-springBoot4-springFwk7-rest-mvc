package com.example.spring7.model;

import lombok.Builder;
import lombok.Data;
import com.example.spring7.model.WineType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class Wine {
    private UUID id;
    private String name;
    private String countryOfOrigin;
    private WineType type;
    private double alcoholContent;
    private BigDecimal price;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;

}
