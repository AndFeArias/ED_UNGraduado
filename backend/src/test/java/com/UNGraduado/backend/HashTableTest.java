package com.UNGraduado.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.UNGraduado.backend.datastructures.HashTable;

class HashTableTest {

    @Test
    void handlesCollisionsAndUpdatesValues() {
        HashTable<CollisionKey, String> table = new HashTable<>(2);
        CollisionKey first = new CollisionKey("first");
        CollisionKey second = new CollisionKey("second");

        assertNull(table.put(first, "one"));
        assertNull(table.put(second, "two"));
        assertEquals("one", table.get(first));
        assertEquals("two", table.get(second));
        assertEquals("one", table.put(first, "updated"));
        assertEquals("updated", table.get(first));
        assertEquals(2, table.size());
    }

    @Test
    void resizesAndRemovesEntries() {
        HashTable<Integer, String> table = new HashTable<>(2);
        for (int i = 0; i < 50; i++) {
            table.put(i, "value-" + i);
        }

        for (int i = 0; i < 50; i++) {
            assertEquals("value-" + i, table.get(i));
        }
        assertTrue(table.containsKey(25));
        assertEquals("value-25", table.remove(25));
        assertFalse(table.containsKey(25));
        assertEquals(49, table.size());
    }

    private record CollisionKey(String value) {
        @Override
        public int hashCode() {
            return 1;
        }
    }
}
