package pl.wsb.systemzamowienproxy.order.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.systemzamowienproxy.order.application.OrderRequestService;
import pl.wsb.systemzamowienproxy.order.dto.NewOrderRequestDTO;
import pl.wsb.systemzamowienproxy.order.dto.OrderRequestResponseDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderRequestController {

    private final OrderRequestService service;

    public OrderRequestController(OrderRequestService service) {
        this.service = service;
    }

    @GetMapping
    public List<OrderRequestResponseDTO> all() {
        return service.all();
    }

    @PostMapping
    public ResponseEntity<OrderRequestResponseDTO> create(@Valid @RequestBody NewOrderRequestDTO request) {
        OrderRequestResponseDTO saved = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }
}