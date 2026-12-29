/**
 *  Java program to store unique numbers in a TreeSet collection.
 */

package com.mycollections;

import java.util.Set;
import java.util.TreeSet;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        Set<Integer> numbers = new TreeSet<>();

        // Add.
        numbers.add(7);
        numbers.add(6);
        numbers.add(3);
        numbers.add(2);
        numbers.add(1);
        numbers.add(5);
        numbers.add(4);

        // Display numbers.
        System.out.println(numbers); // Output: [1, 2, 3, 4, 5, 6, 7]

        // Update.
        numbers.remove(7);
        numbers.add(0);

        // Display numbers.
        System.out.println(numbers); // Output: [0, 1, 2, 3, 4, 5, 6]

        // Clear.
        numbers.clear();

    }
}