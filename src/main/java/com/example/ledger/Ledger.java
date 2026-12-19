package com.example.ledger;

import java.util.ArrayList;
import java.util.List;

/** An append-only list of signed amounts, in cents. */
public class Ledger {
    private final List<Long> entries = new ArrayList<>();

    public void record(long cents) {
        if (cents == 0) {
            throw new IllegalArgumentException("amount must not be zero");
        }
        entries.add(cents);
    }

    public long balance() {
        long total = 0;
        for (long entry : entries) {
            total += entry;
        }
        return total;
    }

    public int size() {
        return entries.size();
    }

    public long largestDebit() {
        long largest = 0;
        for (long entry : entries) {
            if (entry < largest) {
                largest = entry;
            }
        }
        return largest;
    }

    public boolean isOverdrawn() {
        return balance() < 0;
    }

    public long lastEntry() {
        if (entries.isEmpty()) {
            return 0;
        }
        return entries.get(entries.size() - 1);
    }
}
