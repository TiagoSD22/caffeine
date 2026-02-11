package com.example.caffeine;

import com.github.benmanes.caffeine.cache.LoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;

public class LoadingCacheExample {

    public void demonstrate() {
        System.out.println("\n=== Loading Cache ===");

        LoadingCache<String, String> cache = Caffeine.newBuilder()
                .maximumSize(100)
                .build(key -> loadFromDatabase(key));

        System.out.println("user:1 - " + cache.get("user:1"));
        System.out.println("user:2 - " + cache.get("user:2"));
        System.out.println("user:1 - " + cache.get("user:1"));

        System.out.println("\nCache stats:");
        System.out.println("  Size: " + cache.estimatedSize());
    }

    private String loadFromDatabase(String key) {
        System.out.println("  [Loading from database: " + key + "]");
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "data-for-" + key;
    }
}
