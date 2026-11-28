package pl.wsb.systemzamowienproxy.offer.repository;

public interface CourierActivity {
    String getCourierName();
    long getOfferCount();
    Double getAverageFee();
}