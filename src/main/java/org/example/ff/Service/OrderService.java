package org.example.ff.Service;

import lombok.RequiredArgsConstructor;
import org.example.ff.Entity.Order;
import org.example.ff.Entity.Product;
import org.example.ff.Entity.User;
import org.example.ff.Repository.OrderRepository;
import org.example.ff.Repository.ProductRepository;
import org.example.ff.Repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public Order createOrder(Long userId, Long productId, Integer quantity) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getStock() < quantity) {
            throw new RuntimeException("Not enough stock");
        }


        product.setStock(product.getStock() - quantity);
        productRepository.save(product);

        Order order = new Order();
        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(quantity);

        return orderRepository.save(order);
    }
}
