package com.example.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LedgerTest {
    @Test
    void balanceSumsEntries() {
        Ledger ledger = new Ledger();
        ledger.record(500);
        ledger.record(-200);
        assertEquals(300, ledger.balance());
        assertEquals(2, ledger.size());
    }

    @Test
    void zeroAmountIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Ledger().record(0));
    }

    @Test
    void largestDebitIsTheMostNegativeEntry() {
        Ledger ledger = new Ledger();
        ledger.record(100);
        ledger.record(-250);
        ledger.record(-75);
        assertEquals(-250, ledger.largestDebit());
    }

    @Test
    void overdrawnWhenBalanceIsNegative() {
        Ledger ledger = new Ledger();
        ledger.record(-10);
        assertTrue(ledger.isOverdrawn());
        ledger.record(20);
        assertFalse(ledger.isOverdrawn());
    }
}
