package pl.wsb.systemzamowienproxy.order.application;

public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(Long customerId) {
        super("Nie znaleziono klienta o id: " + customerId);
    }
}