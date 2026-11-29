package pl.wsb.systemzamowienproxy.customer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.systemzamowienproxy.customer.entity.Customer;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customers;

    @Test
    @DisplayName("P2 Kurierzy z co najmniej jedną ofertą dostawy z opłatą nie niższą niż podana kwota")
    void p2CouriersWithMinDeliveryFee() {
        List<Customer> found = customers.findCouriersWithMinDeliveryFee(new BigDecimal("30.00"));

        assertThat(found).hasSize(2);
        assertThat(found)
                .extracting(Customer::getFullName)
                .containsExactlyInAnyOrder("Jan Kowalski", "Anna Nowak");
    }
}