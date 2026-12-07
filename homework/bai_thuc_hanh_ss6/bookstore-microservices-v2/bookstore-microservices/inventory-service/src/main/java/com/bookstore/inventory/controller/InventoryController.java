package com.bookstore.inventory.controller;

import com.bookstore.inventory.model.Inventory;
import com.bookstore.inventory.repository.InventoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    private final InventoryRepository inventoryRepository;

    public InventoryController(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @GetMapping
    public List<Inventory> getAllInventories() {
        return inventoryRepository.findAll();
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<Inventory> getByBookId(@PathVariable Long bookId) {
        return inventoryRepository.findByBookId(bookId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Inventory updateInventory(@RequestBody Inventory inventory) {
        return inventoryRepository.save(inventory);
    }
}
