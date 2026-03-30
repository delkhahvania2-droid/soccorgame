package com.example.soccorgame;

import java.util.*;
import java.util.function.Predicate;

// Generic Repository class that manages collections of any entity type
// @param <T> Type parameter bounded to SoccerEntity
public class Repository<T extends SoccerEntity> {
    private List<T> items;

    public Repository() {
        this.items = new ArrayList<>();
    }

    // Add an item to the repository
    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot add null item to repository");
        }
        items.add(item);
    }

    // Get all items from the repository
    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    // Filter items using a predicate
    public List<T> filter(Predicate<T> predicate) {
        if (predicate == null) {
            throw new IllegalArgumentException("Predicate cannot be null");
        }
        List<T> filtered = new ArrayList<>();
        for (T item : items) {
            if (predicate.test(item)) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    // Get the size of the repository
    public int size() {
        return items.size();
    }

    // Check if repository is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Get an iterator for the repository
    public Iterator<T> iterator() {
        return items.iterator();
    }
}