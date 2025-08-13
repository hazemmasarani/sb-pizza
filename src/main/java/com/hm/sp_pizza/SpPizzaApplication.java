package com.hm.sp_pizza;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.hm.sp_pizza.Config.PizzaConfig;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootApplication
public class SpPizzaApplication  implements CommandLineRunner{

	final PizzaConfig pizzaConfig;

	public SpPizzaApplication(PizzaConfig pizzaConfig) {
		this.pizzaConfig = pizzaConfig;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpPizzaApplication.class, args);
	}

    @Override
    public void run(String... args) {
		log.info("\nPizza Configuration: Topping: {}, Sauce: {}, Crust: {}",
				pizzaConfig.getTopping(),
				pizzaConfig.getSauce(),
				pizzaConfig.getCrust()
		);
    }

}
