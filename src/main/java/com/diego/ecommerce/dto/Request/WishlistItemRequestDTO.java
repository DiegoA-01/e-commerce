package com.diego.ecommerce.dto.Request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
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
public class WishlistItemRequestDTO {
    
    @NotNull(message = "El producto es obligatorio")
    private Long productId;

    @Builder.Default
    @Min(value = 1, message = "La cantidad minima es 1")
    private Integer desiredQuantity = 1;
    
}
