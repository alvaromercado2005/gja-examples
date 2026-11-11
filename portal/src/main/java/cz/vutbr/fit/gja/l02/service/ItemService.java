package cz.vutbr.fit.gja.l02.service;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

@Named("l02ItemService")
@ApplicationScoped
public class ItemService {

    private final List<String> items = new ArrayList<>();

    public ItemService() {
        // Initial sample data
        items.add("Item 1: Jakarta EE Overview");
        items.add("Item 2: CDI Basics");
    }

    public List<String> getItems() {
        return items;
    }

    public void addItem(String item) {
        if (item != null && !item.trim().isEmpty()) {
            items.add(item);
        }
    }
}