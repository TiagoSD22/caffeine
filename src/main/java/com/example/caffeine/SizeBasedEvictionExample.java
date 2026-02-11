package com.example.caffeine;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

public class SizeBasedEvictionExample {

    public void demonstrate() {
        System.out.println("\n=== Size-Based Eviction ===");

        Cache<Integer, String> cache = Caffeine.newBuilder()
                .maximumSize(3)
                .build();

        for (int i = 1; i <= 5; i++) {
            cache.put(i, "value" + i);
            System.out.println("Added key" + i + ", cache size: " + cache.estimatedSize());
        }

        System.out.println("\nCache contents after adding 5 items (max size 3):");
        for (int i = 1; i <= 5; i++) {
            String value = cache.getIfPresent(i);
            if (value != null) {
                System.out.println("  key" + i + ": " + value);
            }
        }
    }
}
