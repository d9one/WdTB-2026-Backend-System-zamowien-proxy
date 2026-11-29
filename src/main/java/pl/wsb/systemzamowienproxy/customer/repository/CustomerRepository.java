package pl.wsb.systemzamowienproxy.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.systemzamowienproxy.customer.entity.Customer;

import java.math.BigDecimal;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("""
            select distinct c
            from DeliveryOffer d join d.courier c
            where d.deliveryFee >= :minFee
            """)
    List<Customer> findCouriersWithMinDeliveryFee(@Param("minFee") BigDecimal minFee);
}

