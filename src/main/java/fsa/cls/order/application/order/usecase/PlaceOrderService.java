package fsa.cls.order.application.order.usecase;

import fsa.cls.order.application.order.dto.PlaceOrderCommand;
import fsa.cls.order.application.order.dto.PlaceOrderResult;
import fsa.cls.order.application.order.port.in.PlaceOrderUseCase;
import fsa.cls.order.application.order.port.out.OrderRepository;
import fsa.cls.order.domain.order.entity.Customer;
import fsa.cls.order.domain.order.entity.Item;
import fsa.cls.order.domain.order.entity.Order;
import fsa.cls.order.domain.order.entity.OrderItems;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlaceOrderService implements PlaceOrderUseCase {

    private final OrderRepository orderRepository;

    @Override
    public PlaceOrderResult placeOrder(PlaceOrderCommand command) {
        Customer customer = Customer.builder()
                .customerId(command.getCustomerId())
                .customerName(command.getCustomerName())
                .build();

        List<OrderItems> orderItems = command.getItems().stream()
                .map(item -> OrderItems.builder()
                        .item(Item.builder()
                                .itemId(item.getItemId())
                                .itemName(item.getItemName())
                                .price(item.getPrice())
                                .build())
                        .quantity(item.getQuantity())
                        .build())
                .toList();

        Order order = Order.create(customer, orderItems);

        Order savedOrder = orderRepository.save(order);

        return PlaceOrderResult.builder()
                .orderId(savedOrder.getOrderId())
                .customerId(savedOrder.getCustomer().getCustomerId())
                .totalAmount(savedOrder.getTotalAmount())
                .message("Order placed successfully")
                .build();
    }
}