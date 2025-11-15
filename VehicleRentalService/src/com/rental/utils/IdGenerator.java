package com.rental.utils;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {
    private static final AtomicInteger COUNTER = new AtomicInteger(1);
    public static String next(String prefix) {
        return prefix + "-" + COUNTER.getAndIncrement();
    }
}
