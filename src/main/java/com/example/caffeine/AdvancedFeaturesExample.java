package com.example.caffeine;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.RemovalCause;

public class AdvancedFeaturesExample {

    public void demonstrate() {
        demonstrateRemovalListener();
        demonstrateStatistics();
    }

    private void demonstrateRemovalListener() {
        System.out.println("\n=== Removal Listener ===");

        Cache<String, String> cache = Caffeine.newBuilder()
                .maximumSize(2)
                .removalListener((String key, String value, RemovalCause cause) -> 
                    System.out.println("  Removed: " + key + " = " + value + " (" + cause + ")")
                )
                .build();

        cache.put("key1", "value1");
        cache.put("key2", "value2");
        cache.put("key3", "value3");
        
        cache.invalidate("key3");
    }

    private void demonstrateStatistics() {
        System.out.println("\n=== Cache Statistics ===");

        Cache<String, String> cache = Caffeine.newBuilder()
                .maximumSize(100)
                .recordStats()
                .build();

        cache.put("key1", "value1");
        cache.getIfPresent("key1");
        cache.getIfPresent("key1");
        cache.getIfPresent("key2");
        cache.getIfPresent("key3");

        var stats = cache.stats();
        System.out.println("Hit count: " + stats.hitCount());
        System.out.println("Miss count: " + stats.missCount());
        System.out.println("Hit rate: " + String.format("%.2f%%", stats.hitRate() * 100));
    }
}
