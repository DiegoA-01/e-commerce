package com.diego.ecommerce.dto.Response;

import java.time.LocalDateTime;
import java.util.List;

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
public class WishlistResponseDTO {
    
    private Long id;

    private Long userId;

    private List<WishlistItemResponseDTO> items;

    private LocalDateTime createdAt;
}
