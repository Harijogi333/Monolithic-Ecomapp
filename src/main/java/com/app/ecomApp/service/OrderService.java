package com.app.ecomApp.service;

import com.app.ecomApp.dto.OrderItemDto;
import com.app.ecomApp.dto.OrderResponse;
import com.app.ecomApp.model.*;
import com.app.ecomApp.repository.CartItemRepository;
import com.app.ecomApp.repository.OrderRepository;
import com.app.ecomApp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Optional<OrderResponse> createOrder(String userId) {

        //validate the Cart Items

        List<CartItem> cartItems=cartService.getcartsByUser(userId);
        if(cartItems==null)
        {
            return Optional.empty();
        }

        //validate user

        Optional<User> user=userRepository.findById(Long.valueOf(userId));
        if(user.isEmpty())
        {
            return Optional.empty();
        }

        //Total amount

        BigDecimal totalPrice=cartItems.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO,BigDecimal::add);
        // create order

        Order order=new Order();
        order.setUser(user.get());
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);
        List<OrderItem> orderItems=cartItems.stream().
                map(cartItem ->new OrderItem(null,cartItem.getProduct(),cartItem.getQuantity(),cartItem.getPrice(),order))
                .toList();
        order.setItems(orderItems);
        Order savedOrder=orderRepository.save(order);


        //clear cartItems

        cartService.clearCarts(userId);

        return Optional.of(mapToOrderResponse(savedOrder));


    }

    private OrderResponse mapToOrderResponse(Order order)
    {
        OrderResponse response=new OrderResponse();
        response.setId(order.getId());
        response.setStatus(order.getStatus());
        response.setOrderItem(order.getItems().stream().map(
                item ->new OrderItemDto(item.getId(), item.getProduct().getId(),item.getQuantity(),item.getPrice(),BigDecimal.valueOf(item.getQuantity()).multiply(item.getPrice()))).toList()
        );
        response.setTotalAmount(order.getTotalAmount());
        response.setCreatedAt(order.getCreatedAt());
        return response;

    }
}
