package com.maritime.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maritime.entity.Item;
import com.maritime.repositories.ItemRepository;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public Item createItem(Item item) {
        // You could add backend validation here in the future
        // e.g., checking if the vesselId actually exists in the database
        return itemRepository.save(item);
    }
}