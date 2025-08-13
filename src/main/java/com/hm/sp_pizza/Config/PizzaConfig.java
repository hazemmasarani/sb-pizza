package com.hm.sp_pizza.Config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PizzaConfig {
    String topping;
    String sauce;
    String crust;
}
