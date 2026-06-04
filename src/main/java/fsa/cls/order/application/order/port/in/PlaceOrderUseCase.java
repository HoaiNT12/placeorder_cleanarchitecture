package fsa.cls.order.application.order.port.in;

import fsa.cls.order.application.order.dto.PlaceOrderCommand;
import fsa.cls.order.application.order.dto.PlaceOrderResult;

public interface PlaceOrderUseCase {
    PlaceOrderResult placeOrder(PlaceOrderCommand command);
}