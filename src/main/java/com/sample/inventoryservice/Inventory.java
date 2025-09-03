package com.sample.inventoryservice;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "inventory")
@Getter
@Setter
public class Inventory {

    @Id
    private Long id;
    private Long productId;
    private int quantity;

}
