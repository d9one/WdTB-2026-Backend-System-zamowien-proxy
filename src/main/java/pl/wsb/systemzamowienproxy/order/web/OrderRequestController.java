package pl.wsb.systemzamowienproxy.order.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.systemzamowienproxy.order.application.OrderRequestService;

@RestController
@RequestMapping("/api/orders")
public class OrderRequestController {

    private final OrderRequestService service;

    public OrderRequestController(OrderRequestService service) {
        this.service = service;
    }
}