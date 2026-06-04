package fsa.cls.order.adapter.inbound.web;

import fsa.cls.order.adapter.inbound.web.mapper.OrderWebMapper;
import fsa.cls.order.adapter.inbound.web.request.PlaceOrderRequest;
import fsa.cls.order.adapter.inbound.web.response.PlaceOrderResponse;
import fsa.cls.order.application.order.dto.PlaceOrderResult;
import fsa.cls.order.application.order.port.in.PlaceOrderUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final PlaceOrderUseCase placeOrderUseCase;
    private final OrderWebMapper orderWebMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PlaceOrderResponse placeOrder(@Valid @RequestBody PlaceOrderRequest request) {
        PlaceOrderResult result = placeOrderUseCase.placeOrder(orderWebMapper.toCommand(request));
        return orderWebMapper.toResponse(result);
    }
}