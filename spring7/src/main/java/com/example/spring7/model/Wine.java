package com.example.spring7.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import com.example.spring7.model.WineType;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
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
