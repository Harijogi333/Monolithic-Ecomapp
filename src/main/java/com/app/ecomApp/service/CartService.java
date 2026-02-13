package com.app.ecomApp.service;

import com.app.ecomApp.dto.cartItemRequest;
import com.app.ecomApp.model.CartItem;
import com.app.ecomApp.model.Product;
import com.app.ecomApp.model.User;
import com.app.ecomApp.repository.CartItemRepository;
import com.app.ecomApp.repository.ProductRepository;
import com.app.ecomApp.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;


    public boolean addToCart(String userId, cartItemRequest request) {

        Optional<Product> productOpt=productRepository.findById(request.getProductId());
        if(productOpt.isEmpty())
        {
            return false;
        }

        Product product=productOpt.get();
        if(product.getStockQuantity()<request.getQuantity())
        {
            return  false;
        }

        Optional<User> userOpt=userRepository.findById(Long.valueOf(userId));
        if(userOpt.isEmpty())
        {
            return false;
        }

        User user=userOpt.get();

        CartItem existingCartItem=cartItemRepository.findByUserAndProduct(user,product);
        if(existingCartItem!=null)
        {
            existingCartItem.setQuantity(existingCartItem.getQuantity()+request.getQuantity());
            existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartItemRepository.save(existingCartItem);
        }
        else {

            CartItem cartItem=new CartItem();
            cartItem.setProduct(product);
            cartItem.setUser(user);
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
            cartItemRepository.save(cartItem);

        }
        return true;

    }

    public boolean deleteCart(String userId, Long productId) {

        Optional<User> user=userRepository.findById(Long.valueOf(userId));
        Optional<Product> product=productRepository.findById(productId);
        if(user.isPresent() && product.isPresent() && cartItemRepository.findByUserAndProduct(user.get(),product.get())!=null)
        {
            cartItemRepository.deleteByUserAndProduct(user.get(),product.get());
            return true;
        }
        return false;
    }

    public  List<CartItem> getcartsByUser(String userId) {

        return userRepository.findById(Long.valueOf(userId))
                .map(cartItemRepository::findByUser)
                .orElseGet(List::of);
    }


    public void clearCarts(String userId) {
        userRepository.findById(Long.valueOf(userId)).ifPresent(
                cartItemRepository::deleteByUser
        );
    }
}
