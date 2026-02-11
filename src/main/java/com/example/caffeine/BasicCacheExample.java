package com.example.caffeine;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

public class BasicCacheExample {

    public void demonstrate() {
        System.out.println("\n=== Basic Cache Operations ===");

        Cache<String, String> cache = Caffeine.newBuilder().build();

        cache.put("key1", "value1");
        cache.put("key2", "value2");

        System.out.println("key1: " + cache.getIfPresent("key1"));
        System.out.println("key2: " + cache.getIfPresent("key2"));
        System.out.println("key3: " + cache.getIfPresent("key3"));

        String value = cache.get("key3", k -> "computed-" + k);
        System.out.println("key3 (computed): " + value);

        cache.invalidate("key1");
        System.out.println("key1 after invalidation: " + cache.getIfPresent("key1"));

        System.out.println("Cache size: " + cache.estimatedSize());
    }
}
