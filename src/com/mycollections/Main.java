/**
 *  Java program to add elements to LinkedHashSet.
 */

package com.mycollections;

import java.util.LinkedHashSet;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating an empty LinkedHashSet.
        LinkedHashSet<String> mySet = new LinkedHashSet<>();

        // Adding elements to mySet.
        mySet.add("London");
        mySet.add("Stuttgart");
        mySet.add("Mannheim");
        mySet.add("Dublin");
        mySet.add("New York");
        mySet.add("Birma");
        mySet.add("Tokyo");

        // Printing mySet to console.
        System.out.println(mySet); // Output: [London, Stuttgart, Mannheim, Dublin, New York, Birma, Tokyo]

    }
}