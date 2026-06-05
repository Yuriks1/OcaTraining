package oca.training.juris;
/**
 * CHAPTER 5: USING LOOP CONSTRUCTS
 * 
 * EXAM TOPICS:
 * - for loop (traditional)
 * - Enhanced for loop (for-each)
 * - while loop
 * - do-while loop
 * - break statement
 * - continue statement
 * - Labeled statements
 * - Loop flow and nesting
 * 
 * EXAM OBJECTIVE: Iterate with for, while, and do-while loops
 */

public class Ch5_LoopConstructs {
    
    // ===================================================================
    // 5.1 TRADITIONAL FOR LOOP
    // ===================================================================
    
    /**
     * Traditional for loop:
     * for (initialization; condition; update) {
     *     statements
     * }
     * 
     * Parts:
     * 1. initialization: runs once at start (can declare variable)
     * 2. condition: checked before each iteration
     * 3. update: runs after each iteration
     * 
     * Variable scope: init variable scoped to loop only
     */
    
    public static void traditionalForDemo() {
        System.out.println("\n=== TRADITIONAL FOR LOOP ===");
        
        // Basic for loop
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println(); // prints 0 1 2 3 4
        System.out.println("  → i goes out of scope after loop");
        
        // Backward loop
        System.out.print("Backward: ");
        for (int i = 5; i > 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println(); // prints 5 4 3 2 1
        
        // Multiple variables in initialization
        System.out.print("Nested counters: ");
        for (int i = 1, j = 10; i <= 5; i++, j--) {
            System.out.print(i + "-" + j + " ");
        }
        System.out.println(); // prints 1-10 2-9 3-8 4-7 5-6
        
        // Infinite loop (missing condition = always true)
        int count = 0;
        for (int i = 0; ; i++) { // no condition = infinite
            System.out.print(i + " ");
            if (++count > 3) break; // need break to exit
        }
        System.out.println();
        
        // Loop through array
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.print("Loop through array: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }
    
    // ===================================================================
    // 5.2 ENHANCED FOR LOOP (FOR-EACH)
    // ===================================================================
    
    /**
     * Enhanced for loop (Java 5+):
     * for (type element : collection) {
     *     statements
     * }
     * 
     * Used for:
     * - Arrays
     * - Collections (Iterable)
     * 
     * Advantages:
     * - Cleaner, less error-prone
     * - Cannot modify array/collection while iterating
     * 
     * Cannot use:
     * - When you need index
     * - When you need to modify collection
     * - When you need to iterate backwards
     */
    
    public static void enhancedForDemo() {
        System.out.println("\n=== ENHANCED FOR LOOP (FOR-EACH) ===");
        
        // Array iteration
        int[] primes = {2, 3, 5, 7, 11};
        System.out.print("Array iteration: ");
        for (int prime : primes) {
            System.out.print(prime + " ");
        }
        System.out.println();
        System.out.println("  → prime goes out of scope after loop");
        
        // String array
        String[] colors = {"Red", "Green", "Blue"};
        System.out.println("String array iteration:");
        for (String color : colors) {
            System.out.println("  " + color);
        }
        
        // 2D array
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("2D array iteration:");
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
        
        // Limitation: cannot get index
        System.out.println("Limitation: cannot access index directly");
        System.out.println("If you need index, use traditional for loop");
        
        // Limitation: cannot modify collection size during iteration
        java.util.List<String> list = new java.util.ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        System.out.print("List: ");
        for (String item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }
    
    // ===================================================================
    // 5.3 WHILE LOOP
    // ===================================================================
    
    /**
     * while loop:
     * while (condition) {
     *     statements
     * }
     * 
     * Condition checked BEFORE each iteration
     * If condition false on first check, loop doesn't run
     * Good for "unknown number of iterations"
     */
    
    public static void whileDemo() {
        System.out.println("\n=== WHILE LOOP ===");
        
        // Basic while loop
        int count = 0;
        System.out.print("Count up: ");
        while (count < 5) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println();
        
        // Condition false initially - loop doesn't run
        int x = 10;
        System.out.print("If condition false: ");
        while (x < 5) {
            System.out.print(x + " ");
        }
        System.out.println("(nothing printed, condition false)");
        
        // User input simulation
        int sum = 0;
        int number = 1;
        System.out.println("Sum numbers until negative:");
        while (number > 0) {
            sum += number;
            number--;
        }
        System.out.println("  Sum of 1+2+3+4+5 = " + sum);
        
        // Infinite loop
        int i = 0;
        System.out.print("Infinite loop (with break): ");
        while (true) { // infinite
            System.out.print(i + " ");
            if (++i > 3) break;
        }
        System.out.println();
    }
    
    // ===================================================================
    // 5.4 DO-WHILE LOOP
    // ===================================================================
    
    /**
     * do-while loop:
     * do {
     *     statements
     * } while (condition);
     * 
     * Condition checked AFTER each iteration
     * Loop runs at least ONCE even if condition false
     * Semicolon required after while
     */
    
    public static void doWhileDemo() {
        System.out.println("\n=== DO-WHILE LOOP ===");
        
        // Basic do-while
        int count = 0;
        System.out.print("Count: ");
        do {
            System.out.print(count + " ");
            count++;
        } while (count < 5);
        System.out.println();
        
        // Key difference: runs even if condition false
        int x = 10;
        System.out.print("Do-while with false condition: ");
        do {
            System.out.print(x + " ");
        } while (x < 5); // false, but body executed once
        System.out.println("(x printed once despite false condition)");
        
        // Menu loop example
        int choice = 999;
        int iterations = 0;
        System.out.println("Menu loop (simulated):");
        do {
            if (iterations == 0) {
                System.out.println("  Execute once even if...");
            }
            choice--;
            iterations++;
        } while (choice > 996); // Run about 3 times
        System.out.println("  → Ran " + iterations + " iterations");
        
        // Compare do-while vs while with false condition
        System.out.println("\nwhile vs do-while with false condition:");
        
        // while - doesn't run
        System.out.print("while (false): ");
        
		/*
		 * while (false) { System.out.print("executed "); }
		 * System.out.println("(not executed)");
		 */
        
        
        // do-while - runs once
        System.out.print("do-while (false): ");
        do {
            System.out.print("executed ");
        } while (false);
        System.out.println("(executed once)");
    }
    
    // ===================================================================
    // 5.5 BREAK AND CONTINUE
    // ===================================================================
    
    /**
     * break statement:
     * - Exits (breaks out of) the innermost loop or switch
     * - Can use labeled break to exit outer loop
     * 
     * continue statement:
     * - Skips current iteration, continues to next
     * - Jumps to loop condition/update
     * - Can use labeled continue
     */
    
    public static void breakAndContinueDemo() {
        System.out.println("\n=== BREAK AND CONTINUE ===");
        
        // Simple break - exit loop early
        System.out.print("Simple break (exit at 5): ");
        for (int i = 0; i < 10; i++) {
            if (i == 5) break;
            System.out.print(i + " ");
        }
        System.out.println();
        
        // break in while
        System.out.print("break in while: ");
        int count = 0;
        while (true) {
            System.out.print(count + " ");
            if (++count > 3) break;
        }
        System.out.println();
        
        // Simple continue - skip iteration
        System.out.print("Simple continue (skip odd): ");
        for (int i = 0; i < 6; i++) {
            if (i % 2 == 1) continue; // skip odd numbers
            System.out.print(i + " ");
        }
        System.out.println();
        
        // continue in while
        System.out.print("continue in while: ");
        int num = 0;
        while (num < 5) {
            if (num == 2) {
                num++;
                continue; // skip 2
            }
            System.out.print(num + " ");
            num++;
        }
        System.out.println();
        
        // Nested break (breaks only inner)
        System.out.println("Nested break (inner only):");
        for (int i = 0; i < 3; i++) {
            System.out.print("i=" + i + ": ");
            for (int j = 0; j < 5; j++) {
                if (j == 2) break; // breaks inner loop only
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    
    // ===================================================================
    // 5.6 LABELED STATEMENTS
    // ===================================================================
    
    /**
     * Labeled statements:
     * - Label: statementOrBlock
     * - break label; - exits to label
     * - continue label; - skips to label's loop update
     * 
     * Useful for:
     * - Breaking out of nested loops
     * - Complex loop control
     * 
     * Not commonly used but exam relevant
     */
    
    public static void labeledStatementsDemo() {
        System.out.println("\n=== LABELED STATEMENTS ===");
        
        // Labeled break - exit nested loop
        System.out.println("Labeled break (exit nested):");
        outerLoop:
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == 1 && j == 1) {
                    System.out.println("  Breaking to outerLoop");
                    break outerLoop; // breaks both loops
                }
                System.out.println("  i=" + i + ", j=" + j);
            }
        }
        System.out.println("  After break outerLoop");
        
        // Labeled continue
        System.out.println("\nLabeled continue (skip to next i):");
        outerLoop2:
        for (int i = 0; i < 3; i++) {
            System.out.println("i=" + i);
            for (int j = 0; j < 3; j++) {
                if (j == 1) {
                    System.out.println("  continue outerLoop2");
                    continue outerLoop2; // goes to next i iteration
                }
                System.out.println("  j=" + j);
            }
        }
    }
    
    // ===================================================================
    // 5.7 LOOP FLOW AND NESTING
    // ===================================================================
    
    public static void loopFlowDemo() {
        System.out.println("\n=== LOOP FLOW AND NESTING ===");
        
        // Nested loops - multiple iterations
        System.out.println("Multiplication table (3x3):");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print((i * j) + " ");
            }
            System.out.println();
        }
        
        // Counting iterations
        System.out.println("\nNested loop iteration count:");
        int iterations = 0;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 2; k++) {
                    iterations++;
                }
            }
        }
        System.out.println("2 * 3 * 2 = " + iterations + " iterations");
        
        // Conditional break in nested loop
        System.out.println("\nFind value in 2D array:");
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int search = 5;
        int foundRow = -1, foundCol = -1;
        
        outerSearch:
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == search) {
                    foundRow = i;
                    foundCol = j;
                    break outerSearch; // exit both loops
                }
            }
        }
        System.out.println("Found " + search + " at [" + foundRow + "][" + foundCol + "]");
    }
    
    // ===================================================================
    // MAIN METHOD
    // ===================================================================
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║      CHAPTER 5: LOOP CONSTRUCTS - Comprehensive Guide          ║");
        System.out.println("║  for, enhanced-for, while, do-while, break, continue          ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        traditionalForDemo();
        enhancedForDemo();
        whileDemo();
        doWhileDemo();
        breakAndContinueDemo();
        labeledStatementsDemo();
        loopFlowDemo();
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("EXAM FOCUS POINTS:");
        System.out.println("=".repeat(70));
        System.out.println("✓ Traditional for: initialization; condition; update");
        System.out.println("✓ for loop variable scoped to loop only");
        System.out.println("✓ Enhanced for: for (type element : collection)");
        System.out.println("✓ Enhanced for cannot access index or modify size");
        System.out.println("✓ while checks condition BEFORE iteration");
        System.out.println("✓ do-while checks condition AFTER iteration (runs at least once)");
        System.out.println("✓ Semicolon required after do-while");
        System.out.println("✓ break exits innermost loop/switch");
        System.out.println("✓ continue skips to loop condition/update");
        System.out.println("✓ Labeled break/continue for nested loop control");
        System.out.println("✓ Infinite loops: for(;;) or while(true)");
        System.out.println("=".repeat(70));
    }
}
