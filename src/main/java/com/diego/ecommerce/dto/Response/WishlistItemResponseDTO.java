package com.diego.ecommerce.dto.Response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class WishlistItemResponseDTO {
    
    private Long id;

    private Long productId;

    private String productName;

    private String productDescription;

    private BigDecimal productPrice;

    private Integer stock;

    private Boolean available;

    private Integer desiredQuantity;

    private LocalDateTime addedAt;
    
}
