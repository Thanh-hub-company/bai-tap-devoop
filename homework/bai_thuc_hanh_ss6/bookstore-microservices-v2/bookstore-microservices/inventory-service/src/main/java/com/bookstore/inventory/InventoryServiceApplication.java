package com.bookstore.inventory;

import com.bookstore.inventory.model.Inventory;
import com.bookstore.inventory.repository.InventoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner initInventory(InventoryRepository inventoryRepository) {
        return args -> {
            if (inventoryRepository.count() == 0) {
                inventoryRepository.save(new Inventory(null, 1L, 50));
                inventoryRepository.save(new Inventory(null, 2L, 30));
                inventoryRepository.save(new Inventory(null, 3L, 25));
            }
        };
    }
}
