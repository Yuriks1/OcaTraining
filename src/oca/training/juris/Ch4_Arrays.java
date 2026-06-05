package oca.training.juris;
/**
 * CHAPTER 4: CREATING AND USING ARRAYS
 * 
 * EXAM TOPICS:
 * - Array declaration syntax
 * - Array initialization
 * - Anonymous array creation
 * - Multidimensional arrays
 * - Array length property
 * - ArrayIndexOutOfBoundsException
 * - Array of primitives vs objects
 * - Ragged arrays
 * 
 * EXAM OBJECTIVE: Create and use one-dimensional and multidimensional arrays
 */

public class Ch4_Arrays {
    
    // ===================================================================
    // 4.1 ARRAY DECLARATION AND INITIALIZATION
    // ===================================================================
    
    /**
     * Array Declaration:
     * type[] arrayName;     (preferred)
     * type arrayName[];     (also valid but not preferred)
     * 
     * Initialization:
     * new type[size];       (default initialized)
     * new type[] {val1, val2, ...}; (explicit values)
     * type[] array = {val1, val2, ...}; (shorthand)
     * 
     * Note: Arrays are always objects (heap allocated)
     *       Array variables are references
     *       Arrays have fixed size determined at creation
     */
    
    public static void arrayDeclarationDemo() {
        System.out.println("\n=== ARRAY DECLARATION AND INITIALIZATION ===");
        
        // Declaration without initialization
        int[] numbers; // just declares reference, not yet an array
        // System.out.println(numbers.length); // NullPointerException if we access
        
        // Initialize with size (default initialized)
        int[] integers = new int[5];
        System.out.println("int array (size 5) default values:");
        for (int i = 0; i < integers.length; i++) {
            System.out.println("  [" + i + "] = " + integers[i]); // all 0
        }
        
        // Initialize with values using array literal
        int[] primes = {2, 3, 5, 7, 11};
        System.out.println("\nint array with literal {2, 3, 5, 7, 11}:");
        System.out.println("  primes.length = " + primes.length);
        System.out.println("  First element: " + primes[0] + ", Last: " + primes[4]);
        
        // Initialize with anonymous array
        int[] anonymous = new int[] {10, 20, 30};
        System.out.println("\nAnonymous array new int[] {10, 20, 30}:");
        System.out.println("  Length: " + anonymous.length);
        
        // Array assignment
        int[] array1 = {1, 2, 3};
        int[] array2 = array1; // both reference same array
        array2[0] = 999;
        System.out.println("\nArray assignment (array2 = array1):");
        System.out.println("  array1[0]: " + array1[0] + ", array2[0]: " + array2[0]);
        System.out.println("  → Both reference same array");
        
        // Different bracket styles (both valid, prefer first)
        int[] style1 = {1, 2, 3};  // Preferred
        int style2[] = {1, 2, 3};  // Also valid
        int[] style3, style4[];    // style3 is int[], style4 is int[][]
        System.out.println("\nBracket styles: both valid, first preferred");
    }
    
    // ===================================================================
    // 4.2 ARRAY OF PRIMITIVES VS OBJECTS
    // ===================================================================
    
    static class Student {
        String name;
        int id;
        
        Student(String name, int id) {
            this.name = name;
            this.id = id;
        }
        
        public String toString() {
            return name + " (ID: " + id + ")";
        }
    }
    
    public static void primitiveVsObjectArrayDemo() {
        System.out.println("\n=== ARRAY OF PRIMITIVES VS OBJECTS ===");
        
        // Primitive array - defaults to 0
        int[] primitiveArray = new int[3];
        System.out.println("Primitive int array [3] defaults to: " + primitiveArray[0]);
        
        // Boolean primitive array - defaults to false
        boolean[] boolArray = new boolean[3];
        System.out.println("Primitive boolean array [3] defaults to: " + boolArray[0]);
        
        // Object array - defaults to null
        String[] stringArray = new String[3];
        System.out.println("Object String array [3] defaults to: " + stringArray[0]);
        System.out.println("  → null, not empty string");
        
        // Student object array
        Student[] students = new Student[2];
        students[0] = new Student("Alice", 101);
        students[1] = new Student("Bob", 102);
        System.out.println("\nStudent array:");
        for (int i = 0; i < students.length; i++) {
            System.out.println("  [" + i + "] = " + students[i]);
        }
        
        // Accessing null object array element causes NullPointerException
        System.out.println("\nArray of primitives vs objects:");
        System.out.println("  → Primitives initialized to default (0, false)");
        System.out.println("  → Objects initialized to null");
    }
    
    // ===================================================================
    // 4.3 ARRAY LENGTH AND BOUNDS
    // ===================================================================
    
    /**
     * Array length:
     * - Accessible via .length property (not method)
     * - Final value set at creation
     * - Valid indices: 0 to length-1
     * - Accessing out-of-bounds throws ArrayIndexOutOfBoundsException
     */
    
    public static void arrayLengthAndBoundsDemo() {
        System.out.println("\n=== ARRAY LENGTH AND BOUNDS ===");
        
        int[] array = {10, 20, 30, 40, 50};
        System.out.println("Array: {10, 20, 30, 40, 50}");
        System.out.println("array.length = " + array.length); // 5
        System.out.println("Valid indices: 0 to " + (array.length - 1));
        
        // Accessing valid indices
        System.out.println("First element (index 0): " + array[0]);
        System.out.println("Last element (index " + (array.length - 1) + "): " + array[array.length - 1]);
        
        // Accessing out of bounds
        System.out.println("\nAccessing index 5 (out of bounds):");
        try {
            int value = array[5]; // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  ⚠ ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
        
        // Negative index
        System.out.println("\nAccessing index -1 (negative):");
        try {
            int value = array[-1]; // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  ⚠ ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
        
        // Empty array
        int[] emptyArray = new int[0];
        System.out.println("\nEmpty array: new int[0]");
        System.out.println("  Length: " + emptyArray.length);
    }
    
    // ===================================================================
    // 4.4 MULTIDIMENSIONAL ARRAYS
    // ===================================================================
    
    /**
     * Multidimensional Arrays:
     * - 2D: type[][] array = new type[rows][cols];
     * - Can be ragged (rows have different lengths)
     * - Access: array[row][col]
     * - Array is array of arrays
     */
    
    public static void multidimensionalArrayDemo() {
        System.out.println("\n=== MULTIDIMENSIONAL ARRAYS ===");
        
        // 2D array - rectangular
        int[][] matrix = new int[2][3]; // 2 rows, 3 columns
        System.out.println("2D int array [2][3] (initialized to 0):");
        
        // Populate matrix
        int value = 1;
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                matrix[row][col] = value++;
            }
        }
        
        // Print matrix
        System.out.println("After population:");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
        System.out.println("matrix.length = " + matrix.length + " (rows)");
        System.out.println("matrix[0].length = " + matrix[0].length + " (cols in first row)");
        
        // 2D array with initializer
        int[][] numbers = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("\n2D array with initializer:");
        System.out.println("Accessing [1][2]: " + numbers[1][2]); // 6
        
        // 3D array
        int[][][] cube = new int[2][2][2];
        System.out.println("\n3D array [2][2][2]:");
        cube[0][0][0] = 1;
        cube[1][1][1] = 8;
        System.out.println("cube[0][0][0] = " + cube[0][0][0]);
        System.out.println("cube[1][1][1] = " + cube[1][1][1]);
    }
    
    // ===================================================================
    // 4.5 RAGGED ARRAYS
    // ===================================================================
    
    /**
     * Ragged Arrays:
     * - 2D arrays where rows can have different lengths
     * - Each row is separately initialized
     * - Useful for irregular data structures
     */
    
    public static void raggedArrayDemo() {
        System.out.println("\n=== RAGGED ARRAYS ===");
        
        // Ragged 2D array
        int[][] ragged = new int[3][]; // only specify rows
        ragged[0] = new int[1];  // first row has 1 column
        ragged[1] = new int[2];  // second row has 2 columns
        ragged[2] = new int[4];  // third row has 4 columns
        
        System.out.println("Ragged array (different column lengths):");
        System.out.println("ragged[0].length = " + ragged[0].length);
        System.out.println("ragged[1].length = " + ragged[1].length);
        System.out.println("ragged[2].length = " + ragged[2].length);
        
        // Populate and print
        int value = 1;
        for (int row = 0; row < ragged.length; row++) {
            for (int col = 0; col < ragged[row].length; col++) {
                ragged[row][col] = value++;
            }
        }
        
        System.out.println("\nRagged array contents:");
        for (int row = 0; row < ragged.length; row++) {
            for (int col = 0; col < ragged[row].length; col++) {
                System.out.print(ragged[row][col] + " ");
            }
            System.out.println();
        }
    }
    
    // ===================================================================
    // 4.6 ARRAY VARIABLE DECLARATION VARIATIONS
    // ===================================================================
    
    public static void arrayDeclarationVariationsDemo() {
        System.out.println("\n=== ARRAY VARIABLE DECLARATION VARIATIONS ===");
        
        // Single declaration
        int[] array1 = {1, 2};
        System.out.println("int[] array1: " + array1.length + " elements");
        
        // Multiple declarations in one statement
        int[] array2, array3; // both are int[]
        array2 = new int[2];
        array3 = new int[3];
        System.out.println("int[] array2, array3: array2 has " + array2.length + ", array3 has " + array3.length);
        
        // Bracket confusion
        int array4[], array5; // array4 is int[], array5 is int (NOT int[])
        array4 = new int[2];
        // array5 = {1, 2}; // COMPILE ERROR: array5 is int, not array
        System.out.println("int array4[], array5: array4 is int[], array5 is int");
        
        // Preferred
        int[] array6, array7, array8; // all are int[]
        System.out.println("Preferred: int[] array6, array7, array8");
    }
    
    // ===================================================================
    // 4.7 COMMON ARRAY OPERATIONS
    // ===================================================================
    
    public static void arrayOperationsDemo() {
        System.out.println("\n=== COMMON ARRAY OPERATIONS ===");
        
        int[] numbers = {5, 2, 8, 1, 9, 3};
        
        // Find max
        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) max = num;
        }
        System.out.println("Array: {5, 2, 8, 1, 9, 3}");
        System.out.println("Max: " + max);
        
        // Find min
        int min = numbers[0];
        for (int num : numbers) {
            if (num < min) min = num;
        }
        System.out.println("Min: " + min);
        
        // Sum
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("Sum: " + sum);
        
        // Average
        double average = (double) sum / numbers.length;
        System.out.println("Average: " + average);
        
        // Search for value
        int search = 8;
        int index = -1;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == search) {
                index = i;
                break;
            }
        }
        System.out.println("Index of " + search + ": " + index);
    }
    
    // ===================================================================
    // MAIN METHOD
    // ===================================================================
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║       CHAPTER 4: ARRAYS - Comprehensive Guide                 ║");
        System.out.println("║  Declaration, Initialization, Multidimensional, Ragged        ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        arrayDeclarationDemo();
        primitiveVsObjectArrayDemo();
        arrayLengthAndBoundsDemo();
        multidimensionalArrayDemo();
        raggedArrayDemo();
        arrayDeclarationVariationsDemo();
        arrayOperationsDemo();
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("EXAM FOCUS POINTS:");
        System.out.println("=".repeat(70));
        System.out.println("✓ Array declaration: type[] arrayName; OR type arrayName[];");
        System.out.println("✓ Arrays are objects (heap allocated), size fixed at creation");
        System.out.println("✓ .length property (not method) gives size");
        System.out.println("✓ Valid indices: 0 to length-1");
        System.out.println("✓ ArrayIndexOutOfBoundsException for out-of-bounds access");
        System.out.println("✓ Primitive arrays initialized to 0/false");
        System.out.println("✓ Object arrays initialized to null");
        System.out.println("✓ Anonymous array: new type[] {values}");
        System.out.println("✓ Multidimensional: int[][] array = new int[rows][cols];");
        System.out.println("✓ Ragged arrays: rows can have different lengths");
        System.out.println("✓ int[] arr1, arr2; both are int[] (not int[] arr1, int arr2)");
        System.out.println("=".repeat(70));
    }
}
