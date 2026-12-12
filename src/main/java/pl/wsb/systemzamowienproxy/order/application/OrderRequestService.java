package pl.wsb.systemzamowienproxy.order.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.systemzamowienproxy.customer.entity.Customer;
import pl.wsb.systemzamowienproxy.customer.repository.CustomerRepository;
import pl.wsb.systemzamowienproxy.order.dto.NewOrderRequestDTO;
import pl.wsb.systemzamowienproxy.order.dto.OrderRequestResponseDTO;
import pl.wsb.systemzamowienproxy.order.entity.OrderRequest;
import pl.wsb.systemzamowienproxy.order.entity.OrderStatus;
import pl.wsb.systemzamowienproxy.order.repository.OrderRequestRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class OrderRequestService {

    private final OrderRequestRepository orderRequests;
    private final CustomerRepository customers;

    public OrderRequestService(OrderRequestRepository orderRequests, CustomerRepository customers) {
        this.orderRequests = orderRequests;
        this.customers = customers;
    }

    @Transactional
    public OrderRequestResponseDTO create(NewOrderRequestDTO request) {
        Customer customer = customers.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));

        OrderRequest order = new OrderRequest(
                request.getItemName(),
                request.getBudget(),
                OrderStatus.PENDING,
                request.getOriginCountry(),
                LocalDate.now(),
                customer
        );

        OrderRequest saved = orderRequests.save(order);
        return OrderRequestResponseDTO.from(saved);
    }

    public List<OrderRequestResponseDTO> all() {
        return orderRequests.findAll().stream()
                .map(OrderRequestResponseDTO::from)
                .toList();
    }
}