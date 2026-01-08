package com.example.menuApp;

import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

@RestController
public class MenuController {
    private final MenuRepository repository;

    public MenuController(MenuRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/menu")
    public List<MenuItem> getMenuItem() {
        return repository.findAll();
    }

    @PostMapping("/menu")
    public MenuItem addItem(@RequestBody MenuItem newItem) {
        return repository.save(newItem);
    }

    @DeleteMapping("/menu/{id}")
    public void deleteItem(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @PutMapping("/menu/{id}")
    public MenuItem updateItem(@PathVariable Long id, @RequestBody MenuItem updateData) {
        MenuItem existingItem = repository.findById(id).orElse(null);

        if(existingItem != null) {
            existingItem.setName(updateData.getName());
            existingItem.setPrice(updateData.getPrice());

            return repository.save(existingItem);
        }
        return null;
    }
}
