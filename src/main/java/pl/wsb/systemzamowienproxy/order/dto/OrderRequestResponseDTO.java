package pl.wsb.systemzamowienproxy.order.dto;

import pl.wsb.systemzamowienproxy.order.entity.OrderRequest;
import pl.wsb.systemzamowienproxy.order.entity.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public class OrderRequestResponseDTO {

    private final Long id;
    private final String itemName;
    private final BigDecimal budget;
    private final OrderStatus status;
    private final String originCountry;
    private final LocalDate requestDate;
    private final String customerName;

    public OrderRequestResponseDTO(Long id, String itemName, BigDecimal budget, OrderStatus status,
                                   String originCountry, LocalDate requestDate, String customerName) {
        this.id = id;
        this.itemName = itemName;
        this.budget = budget;
        this.status = status;
        this.originCountry = originCountry;
        this.requestDate = requestDate;
        this.customerName = customerName;
    }

    public static OrderRequestResponseDTO from(OrderRequest o) {
        return new OrderRequestResponseDTO(
                o.getId(),
                o.getItemName(),
                o.getBudget(),
                o.getStatus(),
                o.getOriginCountry(),
                o.getRequestDate(),
                o.getCustomer().getFullName()
        );
    }

    public Long getId() { return id; }
    public String getItemName() { return itemName; }
    public BigDecimal getBudget() { return budget; }
    public OrderStatus getStatus() { return status; }
    public String getOriginCountry() { return originCountry; }
    public LocalDate getRequestDate() { return requestDate; }
    public String getCustomerName() { return customerName; }
}