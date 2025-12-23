package com.mobilestore.service;

import com.mobilestore.entity.CartItem;
import java.util.List;

public interface CartService {

    void addToCart(Long mobileId);

    List<CartItem> getCartItems();

    void increaseQty(Long id);

    void decreaseQty(Long id);

    void removeItem(Long id);
}
