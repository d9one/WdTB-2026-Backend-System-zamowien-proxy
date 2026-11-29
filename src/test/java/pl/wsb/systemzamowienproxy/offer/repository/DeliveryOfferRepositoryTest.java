package pl.wsb.systemzamowienproxy.offer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3DeliveryOfferRepositoryTest {

    @Autowired
    private DeliveryOfferRepository deliveryOffers;

    @Test
    @DisplayName("P3 Aktywność kurierów: liczba ofert i średnia opłata za dostawę")
    void p3CourierActivity() {
        List<CourierActivity> result = deliveryOffers.findCourierActivity();

        assertThat(result).hasSize(3);
        assertThat(result.get(0).getOfferCount()).isGreaterThanOrEqualTo(result.get(1).getOfferCount());
        assertThat(result)
                .extracting(CourierActivity::getCourierName)
                .contains("Anna Nowak", "Jan Kowalski", "Piotr Wiśniewski");
    }
}