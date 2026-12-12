package pl.wsb.systemzamowienproxy.order.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.systemzamowienproxy.customer.repository.CustomerRepository;
import pl.wsb.systemzamowienproxy.order.repository.OrderRequestRepository;

@Service
@Transactional(readOnly = true)
public class OrderRequestService {

    private final OrderRequestRepository orderRequests;
    private final CustomerRepository customers;

    public OrderRequestService(OrderRequestRepository orderRequests, CustomerRepository customers) {
        this.orderRequests = orderRequests;
        this.customers = customers;
    }
}