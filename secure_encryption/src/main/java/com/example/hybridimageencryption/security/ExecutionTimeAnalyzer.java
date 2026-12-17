package com.example.hybridimageencryption.security;

import org.springframework.stereotype.Component;

@Component
public class ExecutionTimeAnalyzer {

    public long start() {
        return System.currentTimeMillis();
    }

    public long stop(long startTime) {
        return System.currentTimeMillis() - startTime;
    }

    public long startNanos() {
        return System.nanoTime();
    }

    public double elapsedMillis(long startNanos) {
        return (System.nanoTime() - startNanos) / 1_000_000.0;
    }

    public double elapsedMillis(long startNanos, long endNanos) {
        return (endNanos - startNanos) / 1_000_000.0;
    }
}