package org.example.filterdauthrestcall.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.filterdauthrestcall.model.Order;
import org.example.filterdauthrestcall.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class OrderController {

    private OrderService orderService;
    ObjectMapper objectMapper = new ObjectMapper();

    @RequestMapping(method = RequestMethod.GET, value="/orders")
   public @ResponseBody ResponseEntity<List<String>> getAllOrders() {
        
        return ResponseEntity.ok(List.of("order 1","order 2"));
   }

   @RequestMapping(method = RequestMethod.POST, value = "/create_order")
   public @ResponseBody ResponseEntity<String> addNewOrder(@RequestBody Order order) {
        return ResponseEntity.status(HttpStatus.CREATED).body("Order created");
   }

}
