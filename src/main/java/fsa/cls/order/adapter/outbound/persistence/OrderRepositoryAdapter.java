package fsa.cls.order.adapter.outbound.persistence;

import fsa.cls.order.application.order.port.out.OrderRepository;
import fsa.cls.order.domain.order.entity.Order;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class OrderRepositoryAdapter implements OrderRepository {

    private final Map<String, Order> storage = new ConcurrentHashMap<>();

    @Override
    public Order save(Order order) {
        storage.put(order.getOrderId(), order);
        return order;
    }
}