package fsa.cls.order.application.order.port.out;

import fsa.cls.order.domain.order.entity.Order;

public interface OrderRepository {
    Order save(Order order);
}