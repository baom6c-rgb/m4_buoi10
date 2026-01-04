package com.codegym.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    // key: productId, value: quantity
    private Map<Long, Integer> items = new LinkedHashMap<>();

    public Cart() {}

    public Map<Long, Integer> getItems() {
        return items;
    }

    public void add(Long productId, int qty) {
        if (qty <= 0) qty = 1;
        items.put(productId, items.getOrDefault(productId, 0) + qty);
    }

    public void update(Long productId, int qty) {
        if (qty <= 0) items.remove(productId);
        else items.put(productId, qty);
    }

    public void remove(Long productId) {
        items.remove(productId);
    }

    public int totalItems() {
        return items.values().stream().mapToInt(Integer::intValue).sum();
    }

    public int distinctItems() {
        return items.size();
    }

    public void clear() {
        items.clear();
    }
}
