package pl.wsb.systemzamowienproxy.order.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.systemzamowienproxy.order.entity.OrderRequest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1OrderRequestRepositoryTest {

    @Autowired
    private OrderRequestRepository orderRequests;

    @Test
    @DisplayName("P1 Zamówienia klientów z podanego kraju, od największego budżetu")
    void p1OrdersByCustomerCountry() {
        List<OrderRequest> found = orderRequests.findByCustomer_Address_CountryOrderByBudgetDesc("Polska");

        assertThat(found).hasSize(3);
        assertThat(found.get(0).getBudget()).isEqualByComparingTo(new BigDecimal("200.00"));
        assertThat(found.get(1).getBudget()).isEqualByComparingTo(new BigDecimal("150.00"));
        assertThat(found.get(2).getBudget()).isEqualByComparingTo(new BigDecimal("50.00"));
    }
}