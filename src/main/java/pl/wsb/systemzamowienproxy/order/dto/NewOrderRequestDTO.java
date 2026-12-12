package pl.wsb.systemzamowienproxy.order.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class NewOrderRequestDTO {

    @NotNull
    private Long customerId;

    @NotBlank
    @Size(max = 100)
    private String itemName;

    @NotNull
    @Positive
    private BigDecimal budget;

    @NotBlank
    @Size(max = 50)
    private String originCountry;

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public BigDecimal getBudget() { return budget; }
    public void setBudget(BigDecimal budget) { this.budget = budget; }

    public String getOriginCountry() { return originCountry; }
    public void setOriginCountry(String originCountry) { this.originCountry = originCountry; }
}