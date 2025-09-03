package com.sample.inventoryservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1")
public class InventoryServiceRestController {

    private static final Logger logger = LoggerFactory.getLogger(InventoryServiceRestController.class);

    @Autowired
    InventoryRepository inventoryRepository;

    @GetMapping("inventories")
    public List<Inventory> getAllInventoryItems() {
        return inventoryRepository.findAll();
    }

    @PostMapping("updateInventory")
    public Inventory updateInventory(Inventory inventoryItem) {
        return inventoryRepository.save(inventoryItem);
    }
}
