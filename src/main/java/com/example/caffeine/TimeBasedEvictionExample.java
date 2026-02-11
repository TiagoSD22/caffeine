package com.example.caffeine;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

import java.util.concurrent.TimeUnit;

public class TimeBasedEvictionExample {

    public void demonstrate() throws InterruptedException {
        demonstrateExpireAfterWrite();
        demonstrateExpireAfterAccess();
    }

    private void demonstrateExpireAfterWrite() throws InterruptedException {
        System.out.println("\n=== Expire After Write ===");

        Cache<String, String> cache = Caffeine.newBuilder()
                .expireAfterWrite(2, TimeUnit.SECONDS)
                .build();

        cache.put("key1", "value1");
        System.out.println("Initial: " + cache.getIfPresent("key1"));

        Thread.sleep(1000);
        System.out.println("After 1s: " + cache.getIfPresent("key1"));

        Thread.sleep(1500);
        System.out.println("After 2.5s total: " + cache.getIfPresent("key1"));
    }

    private void demonstrateExpireAfterAccess() throws InterruptedException {
        System.out.println("\n=== Expire After Access ===");

        Cache<String, String> cache = Caffeine.newBuilder()
                .expireAfterAccess(2, TimeUnit.SECONDS)
                .build();

        cache.put("key1", "value1");
        System.out.println("Initial: " + cache.getIfPresent("key1"));

        Thread.sleep(1000);
        System.out.println("After 1s: " + cache.getIfPresent("key1"));

        Thread.sleep(1000);
        System.out.println("After 2s (accessed at 1s): " + cache.getIfPresent("key1"));

        Thread.sleep(2500);
        System.out.println("After 4.5s total (no access for 2.5s): " + cache.getIfPresent("key1"));
    }
}
