package com.diego.ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.diego.ecommerce.dto.Request.ProductsRequestDTO;
import com.diego.ecommerce.dto.Response.ProductsResponseDTO;
import com.diego.ecommerce.dto.Response.ResponseGlobalDTO;
import com.diego.ecommerce.service.ProductsService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@Validated
public class ProductsController {

    public final ProductsService productsService;

    @PostMapping
    public ResponseEntity<ResponseGlobalDTO<ProductsResponseDTO>> createdProduct(@Valid @RequestBody ProductsRequestDTO request){

        ProductsResponseDTO response = productsService.createdProduct(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
            ResponseGlobalDTO.<ProductsResponseDTO>builder()
                            .message("Producto creado exitosamente")
                            .data(response)
                            .build()
        );
    }

    @GetMapping
    public ResponseEntity<ResponseGlobalDTO<List<ProductsResponseDTO>>> listProduct(){
        List<ProductsResponseDTO> product =productsService.listProduct();

        return ResponseEntity.ok(
            ResponseGlobalDTO.<List<ProductsResponseDTO>>builder()
                            .message("Lsita de usuarios obtenida correctamente")
                            .data(product)
                            .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseGlobalDTO<ProductsResponseDTO>> showId(@Valid @PathVariable Long id, HttpServletRequest request){

        ProductsResponseDTO response = productsService.showId(id);

        return ResponseEntity.ok(
            ResponseGlobalDTO.<ProductsResponseDTO>builder()
                            .message("Usuario encontrado correctamente")
                            .data(response)
                            .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseGlobalDTO<ProductsResponseDTO>> updateId(@Valid @PathVariable Long id, @RequestBody ProductsRequestDTO request, HttpServletRequest httpRequest){

        ProductsResponseDTO product = productsService.updateId(id, request);

        return ResponseEntity.ok(
            ResponseGlobalDTO.<ProductsResponseDTO>builder()
                            .message("Usuario actualizado correctamente")
                            .data(product)
                            .build()   
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseGlobalDTO<ProductsResponseDTO>> deletedProducId(@PathVariable Long id){
        productsService.deletedProducId(id);

        return ResponseEntity.ok(
            ResponseGlobalDTO.<ProductsResponseDTO>builder()
                            .message("Usuario eliminado correctamente")
                            .build()   
        );
    }
}
