# Fantasy Inventory System (JavaBasics_Task_80_V0.1)

## 📖 Description
This project simulates a basic inventory system for a fantasy game. It illustrates the fundamental concepts of array declaration, memory allocation for a specific capacity, and the use of zero-based indexing to store and retrieve data.

## 📋 Requirements Compliance
Task 80:
**Initialize a 5-slot inventory and store an artifact in the first slot.**

**Requirements:**
- Declare an `int[] inventorySlots`.
- Allocate space for 5 integer elements.
- Assign the value `7` to the first slot (index `0`).
- Print the value of the first slot to the console for verification.

## 🚀 Architectural Stack
- **Memory Management**: Allocating a fixed-size buffer in the heap using the `new` keyword.
- **Zero-Based Indexing**: Reinforcing that the starting position of any array in Java is always `0`.

## 🏗️ Implementation Details
- **Default Values**: Upon initialization with `new int[5]`, all other slots (indices 1 to 4) are automatically set to `0` by the Java Virtual Machine.
- **Access Complexity**: Accessing `inventorySlots[0]` is an $O(1)$ operation, meaning it happens instantly regardless of the total size of the backpack.



## 📋 Expected result
```text
First inventory slot contains artifact: 7
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── FantasyInventory.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class FantasyInventory {
    public static void main(String[] args) {
        int[] inventorySlots = new int[5];
        inventorySlots[0] = 7;
        System.out.println("First inventory slot contains artifact: " + inventorySlots[0]);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
