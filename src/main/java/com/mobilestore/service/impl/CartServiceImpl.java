package com.mobilestore.service.impl;

import com.mobilestore.entity.CartItem;
import com.mobilestore.entity.Mobile;
import com.mobilestore.repository.CartRepository;
import com.mobilestore.repository.MobileRepository;
import com.mobilestore.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private MobileRepository mobileRepo;

    @Override
    public void addToCart(Long mobileId) {
        Mobile mobile = mobileRepo.findById(mobileId)
                .orElseThrow(() -> new RuntimeException("Mobile not found"));

        CartItem existing = cartRepo.findByMobileId(mobileId);

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + 1);
            cartRepo.save(existing);
        } else {
            CartItem item = new CartItem();
            item.setMobile(mobile);
            item.setQuantity(1);
            cartRepo.save(item);
        }
    }

    @Override
    public List<CartItem> getCartItems() {
        return cartRepo.findAll();
    }

    @Override
    public void increaseQty(Long id) {
        CartItem item = cartRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setQuantity(item.getQuantity() + 1);
        cartRepo.save(item);
    }

    @Override
    public void decreaseQty(Long id) {
        CartItem item = cartRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        if (item.getQuantity() > 1) {
            item.setQuantity(item.getQuantity() - 1);
            cartRepo.save(item);
        } else {
            cartRepo.delete(item);
        }
    }

    @Override
    public void removeItem(Long id) {
        cartRepo.deleteById(id);
    }
}
