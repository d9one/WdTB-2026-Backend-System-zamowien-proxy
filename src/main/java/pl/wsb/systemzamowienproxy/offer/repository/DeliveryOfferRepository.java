package pl.wsb.systemzamowienproxy.offer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.systemzamowienproxy.offer.entity.DeliveryOffer;

import java.util.List;

public interface DeliveryOfferRepository extends JpaRepository<DeliveryOffer, Long> {

    @Query("""
            select c.fullName as courierName, count(d) as offerCount, avg(d.deliveryFee) as averageFee
            from DeliveryOffer d join d.courier c
            group by c.fullName
            order by count(d) desc, c.fullName asc
            """)
    List<CourierActivity> findCourierActivity();
}