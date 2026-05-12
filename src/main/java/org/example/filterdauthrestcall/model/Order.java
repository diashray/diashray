package org.example.filterdauthrestcall.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@JsonIgnoreProperties(ignoreUnknown = true)
public class Order {

    @JsonProperty("order_id")
    private String orderId;

    @JsonProperty("cart_items")
    private List<String> cartItems;

    @JsonProperty("total_value")
    private BigDecimal totalCost;

    @JsonIgnore
    private  String internalVariable;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String email;
}
