package com.github.mako321.knapsack;

import java.util.List;

public record KnapsackProblem(List<Item> items, int capacity) {

    public KnapsackProblem {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Items list must not be empty");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        items = List.copyOf(items);
    }

    public int size() {
        return items.size();
    }

    public Item itemAt(int index) {
        return items.get(index);
    }
}
