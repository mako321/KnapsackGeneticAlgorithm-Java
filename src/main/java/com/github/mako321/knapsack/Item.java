package com.github.mako321.knapsack;

public record Item(String name, int value, int weight) {

    public Item {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Item name must not be blank");
        }
        if (value < 0) {
            throw new IllegalArgumentException("Item value must not be negative");
        }
        if (weight <= 0) {
            throw new IllegalArgumentException("Item weight must be positive");
        }
    }
}
