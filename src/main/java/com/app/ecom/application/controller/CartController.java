package com.app.ecom.application.controller;

import com.app.ecom.application.dto.CartItemRequest;
import com.app.ecom.application.dto.ProductRequest;
import com.app.ecom.application.dto.ProductResponse;
import com.app.ecom.application.model.CartItem;
import com.app.ecom.application.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor

public class CartController {

    private final CartService cartService;

@PostMapping
    public ResponseEntity<String> addToCart(
            @RequestHeader("X-User-ID") String userId ,
            @RequestBody CartItemRequest request){
            if(!cartService.addToCart(userId , request)){
                return ResponseEntity.badRequest().body("Product out of stock or User not found or product not found");
            }
             return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> removeFromCart( @RequestHeader("X-User-ID") String userId, @PathVariable  Long productId) {
        boolean deleted = cartService.deleteItemFromCart(userId,productId);
        return deleted  ? ResponseEntity.noContent().build(): ResponseEntity.notFound().build();
    }

    @GetMapping

    public ResponseEntity<List<CartItem>>getCart(@RequestHeader("X-User-ID") String userId){
        return  ResponseEntity.ok(cartService.getCart(userId));
    }

}
