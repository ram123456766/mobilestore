package com.mobilestore.controller;

import com.mobilestore.dto.CartRequest;
import com.mobilestore.entity.CartItem;
import com.mobilestore.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<String> addToCart(@RequestBody CartRequest request) {
        cartService.addToCart(request.getMobileId());
        return ResponseEntity.ok("Added to cart");
    }

    @GetMapping("/items")
    public List<CartItem> getCartItems() {
        return cartService.getCartItems();
    }

    @PostMapping("/increase/{id}")
    public ResponseEntity<String> increaseQty(@PathVariable Long id) {
        cartService.increaseQty(id);
        return ResponseEntity.ok("Quantity increased");
    }

    @PostMapping("/decrease/{id}")
    public ResponseEntity<String> decreaseQty(@PathVariable Long id) {
        cartService.decreaseQty(id);
        return ResponseEntity.ok("Quantity decreased");
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<String> removeItem(@PathVariable Long id) {
        cartService.removeItem(id);
        return ResponseEntity.ok("Item removed");
    }
}
