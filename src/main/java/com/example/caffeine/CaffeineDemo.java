package com.example.caffeine;

public class CaffeineDemo {

    public static void main(String[] args) {
        try {
            new BasicCacheExample().demonstrate();
            new SizeBasedEvictionExample().demonstrate();
            new TimeBasedEvictionExample().demonstrate();
            new LoadingCacheExample().demonstrate();
            new AdvancedFeaturesExample().demonstrate();
            
            System.out.println("\n=== Demo Complete ===");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
