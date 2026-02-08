package com.yurii.pavlenko;

/**
 * FantasyInventory: Simulates a simple game inventory system.
 * Demonstrates array initialization for a fixed size and assigning
 * a value to the first element (index 0).
 */
public class FantasyInventory {
    public static void main(String[] args) {
        // Step 1: Creating a backpack with capacity for 5 items
        int[] inventorySlots = new int[5];

        // Step 2: Placing the mysterious artifact (ID: 7) into the first slot
        // Computers start counting from 0
        inventorySlots[0] = 7;

        // Step 3: Verifying the item in the first slot
        System.out.println("First inventory slot contains artifact: " + inventorySlots[0]);
    }
}