package com.hm.sp_pizza.Config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Configuration
@ConfigurationProperties(prefix = "pizza")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class PizzaConfig {
    String topping;
    String sauce;
    String crust;
}
