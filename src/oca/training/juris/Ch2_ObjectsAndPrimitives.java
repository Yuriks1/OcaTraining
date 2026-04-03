package oca.training.juris;
/**
 * CHAPTER 2: WORKING WITH OBJECTS AND PRIMITIVES
 * 
 * EXAM TOPICS:
 * - Declaring and initializing objects
 * - Using references vs primitives
 * - Understanding string immutability
 * - String literal pool
 * - Wrapper classes (Integer, Long, Double, Boolean, etc.)
 * - Autoboxing and unboxing
 * - Garbage collection candidates
 * 
 * EXAM OBJECTIVE: Work with variables and their scope, understand objects and references,
 * identify correct application of methods and fields
 */

public class Ch2_ObjectsAndPrimitives {
    
    // ===================================================================
    // 2.1 REFERENCES VS PRIMITIVES
    // ===================================================================
    
    /**
     * Primitives:
     * - Store the actual value in memory
     * - Passed by value (copy of value)
     * - Variables point directly to values
     * - Stack allocated
     * 
     * Objects/References:
     * - Store a reference (memory address) to the object
     * - Passed by reference (copy of address)
     * - Variables point to objects on the heap
     * - Heap allocated
     */
    
    public static void primitiveVsReferenceDemo() {
        System.out.println("\n=== PRIMITIVES VS REFERENCES ===");
        
        // Primitives - passed by VALUE
        int primitive1 = 10;
        int primitive2 = primitive1; // copies the VALUE
        primitive2 = 20;
        System.out.println("Primitive1: " + primitive1 + ", Primitive2: " + primitive2);
        System.out.println("  → Changing primitive2 doesn't affect primitive1 (different values)");
        
        // References - passed by REFERENCE (address)
        StringBuilder sb1 = new StringBuilder("Hello");
        StringBuilder sb2 = sb1; // copies the REFERENCE (same object)
        sb2.append(" World");
        System.out.println("sb1: " + sb1 + ", sb2: " + sb2);
        System.out.println("  → Changing sb2 affects sb1 (same object in memory)");
        
        // Making sb1 and sb2 point to different objects
        sb1 = new StringBuilder("Goodbye");
        System.out.println("After new assignment - sb1: " + sb1 + ", sb2: " + sb2);
        System.out.println("  → Now they point to different objects");
    }
    
    // ===================================================================
    // 2.2 STRING IMMUTABILITY
    // ===================================================================
    
    /**
     * String Immutability Key Points:
     * - Strings CANNOT be changed after creation
     * - String operations ALWAYS return a new String
     * - Original string is never modified
     * - Immutability is a fundamental String characteristic
     * 
     * String Literal Pool:
     * - Java stores string literals in a special memory region (String pool)
     * - Identical literals point to the SAME object in pool
     * - new String() creates a new object on heap (not in pool)
     */
    
    public static void stringImmutabilityDemo() {
        System.out.println("\n=== STRING IMMUTABILITY ===");
        
        String original = "Hello";
        String result = original.concat(" World");
        
        System.out.println("Original: " + original);
        System.out.println("Result:   " + result);
        System.out.println("  → concat() returns NEW string, original unchanged");
        
        // Uppercase doesn't change original
        String lowercase = "hello";
        String uppercase = lowercase.toUpperCase();
        System.out.println("\nLowercase: " + lowercase);
        System.out.println("Uppercase: " + uppercase);
        System.out.println("  → toUpperCase() returns NEW string");
        
        // Common mistake - reassigning
        String s = "Cat";
        // If we want to change, we MUST reassign:
        s = s.concat(" Dog");
        System.out.println("Modified: " + s);
        System.out.println("  → Must reassign to use the new string");
    }
    
    // ===================================================================
    // 2.3 STRING LITERAL POOL
    // ===================================================================
    
    /**
     * String Literal Pool Details:
     * - Literals in code ("string") are placed in pool automatically
     * - new String("string") creates heap object, can add to pool with intern()
     * - Multiple references to same literal = same object (addresses equal)
     * - == checks reference equality, .equals() checks content
     */
    
    public static void stringPoolDemo() {
        System.out.println("\n=== STRING LITERAL POOL ===");
        
        // Both point to SAME object in pool
        String s1 = "Java";
        String s2 = "Java";
        System.out.println("s1 == s2: " + (s1 == s2)); // true (same reference)
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true (same content)
        
        // new String() creates separate heap object
        String s3 = new String("Java");
        System.out.println("\nWith new String():");
        System.out.println("s1 == s3: " + (s1 == s3)); // false (different objects)
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true (same content)
        
        // intern() adds to pool if not present
        String s4 = new String("Java").intern();
        System.out.println("\nWith intern():");
        System.out.println("s1 == s4: " + (s1 == s4)); // true (both in pool)
        System.out.println("s1.equals(s4): " + s1.equals(s4)); // true (same content)
        
        // String concatenation
        String s5 = "Hello";
        String s6 = "World";
        String s7 = "Hello" + "World"; // Compile-time concatenation
        String s8 = s5 + s6;           // Runtime concatenation (new object)
        
        System.out.println("\nConcatenation:");
        System.out.println("Literal concat == another literal: " + ("HelloWorld" == s7)); // true
        System.out.println("Runtime concat == another literal: " + ("HelloWorld" == s8)); // false
    }
    
    // ===================================================================
    // 2.4 WRAPPER CLASSES
    // ===================================================================
    
    /**
     * Wrapper Classes:
     * - Each primitive has a corresponding wrapper class
     * - byte -> Byte, short -> Short, int -> Integer, long -> Long
     * - float -> Float, double -> Double, boolean -> Boolean, char -> Character
     * - Wrapper objects are IMMUTABLE
     * - null is a valid value for wrapper objects
     */
    
    public static void wrapperClassesDemo() {
        System.out.println("\n=== WRAPPER CLASSES ===");
        
        // Creating wrapper objects
        Integer intObj = Integer.valueOf(100);      // explicit boxing
        Integer intObj2 = 100;                       // autoboxing (Java 5+)
        Long longObj = Long.valueOf(1000L);
        Double doubleObj = 50.5;
        Boolean boolObj = true;
        Character charObj = 'A';
        
        System.out.println("Integer: " + intObj);
        System.out.println("Long: " + longObj);
        System.out.println("Double: " + doubleObj);
        System.out.println("Boolean: " + boolObj);
        System.out.println("Character: " + charObj);
        
        // Useful wrapper methods
        System.out.println("\nWrapper Methods:");
        System.out.println("Integer.parseInt(\"123\"): " + Integer.parseInt("123"));
        System.out.println("Double.parseDouble(\"3.14\"): " + Double.parseDouble("3.14"));
        System.out.println("Boolean.parseBoolean(\"true\"): " + Boolean.parseBoolean("true"));
        System.out.println("Integer.toHexString(255): " + Integer.toHexString(255));
        System.out.println("Integer.toBinaryString(5): " + Integer.toBinaryString(5));
        System.out.println("Math.max(10, 20): " + Math.max(10, 20));
        System.out.println("Math.min(10, 20): " + Math.min(10, 20));
    }
    
    // ===================================================================
    // 2.5 AUTOBOXING AND UNBOXING
    // ===================================================================
    
    /**
     * Autoboxing (Java 5+):
     * - Automatic conversion of primitive to wrapper
     * - int -> Integer, double -> Double, etc.
     * - Happens in assignments and method calls
     * 
     * Unboxing (Java 5+):
     * - Automatic conversion of wrapper to primitive
     * - Integer -> int, Double -> double, etc.
     * - Can throw NullPointerException if wrapper is null
     */
    
    public static void autoboxingUnboxingDemo() {
        System.out.println("\n=== AUTOBOXING AND UNBOXING ===");
        
        // Autoboxing
        int primitive = 50;
        Integer wrapped = primitive; // autoboxing
        System.out.println("Autoboxing primitive to wrapper: " + wrapped);
        
        // Unboxing
        Integer objInt = 100;
        int unwrapped = objInt; // unboxing
        System.out.println("Unboxing wrapper to primitive: " + unwrapped);
        
        // In operations
        Integer a = 10;
        Integer b = 20;
        int sum = a + b; // both unboxed, then added
        System.out.println("Integer a + Integer b = " + sum);
        
        // Common mistake - null unboxing causes NullPointerException
        Integer nullable = null;
        try {
            int value = nullable; // NullPointerException!
        } catch (NullPointerException e) {
            System.out.println("  ⚠ Null unboxing throws NullPointerException");
        }
        
        // Wrapper equality - use .equals() not ==
        Integer int1 = 100;
        Integer int2 = 100;
        Integer int3 = new Integer(100);
        
        System.out.println("\nWrapper Equality (Integer caches -128 to 127):");
        System.out.println("int1 == int2 (both 100): " + (int1 == int2)); // true (cached)
        System.out.println("int1 == int3 (new Int(100)): " + (int1 == int3)); // false (different objects)
        System.out.println("int1.equals(int3): " + int1.equals(int3)); // true (content)
        
        // Outside cache
        Integer large1 = 1000;
        Integer large2 = 1000;
        System.out.println("large1 == large2 (both 1000): " + (large1 == large2)); // false (not cached)
        System.out.println("large1.equals(large2): " + large1.equals(large2)); // true (content)
    }
    
    // ===================================================================
    // 2.6 OBJECT CREATION AND REFERENCES
    // ===================================================================
    
    static class Person {
        String name;
        int age;
        
        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        public String toString() {
            return name + " (age " + age + ")";
        }
    }
    
    public static void objectCreationDemo() {
        System.out.println("\n=== OBJECT CREATION ===");
        
        // Object creation and reference
        Person person1 = new Person("Alice", 30);
        System.out.println("Created: " + person1);
        
        // Reference assignment
        Person person2 = person1;
        System.out.println("person2 = person1: " + person2);
        System.out.println("person1 == person2: " + (person1 == person2)); // true (same object)
        
        // Both references point to same object
        person2.name = "Alicia";
        System.out.println("After changing person2.name:");
        System.out.println("  person1: " + person1); // also changed!
        System.out.println("  person2: " + person2);
        
        // Creating new object
        Person person3 = new Person("Bob", 25);
        System.out.println("\nNew object: " + person3);
        System.out.println("person1 == person3: " + (person1 == person3)); // false (different objects)
        
        // null reference
        Person person4 = null;
        System.out.println("null reference: " + person4); // prints "null"
        try {
            int age = person4.age; // NullPointerException!
        } catch (NullPointerException e) {
            System.out.println("  ⚠ Accessing null reference throws NullPointerException");
        }
    }
    
    // ===================================================================
    // 2.7 GARBAGE COLLECTION CANDIDATES
    // ===================================================================
    
    /**
     * Garbage Collection:
     * - Objects with NO references are eligible for garbage collection
     * - GC is automatic (cannot force it, System.gc() is just a request)
     * - An object becomes a GC candidate when:
     *   1. All references are set to null
     *   2. Reference variable goes out of scope
     *   3. Reference variable is reassigned to another object
     */
    
    public static void garbageCollectionDemo() {
        System.out.println("\n=== GARBAGE COLLECTION CANDIDATES ===");
        
        // Object created and eligible for GC
        Person p1 = new Person("Charlie", 35);
        System.out.println("Created p1: " + p1);
        
        // Object still has reference, NOT eligible
        Person p2 = p1;
        p1 = null;
        System.out.println("p1 = null, but p2 still references: " + p2);
        System.out.println("  → Object still in memory (not GC candidate)");
        
        // Now p2 set to null
        p2 = null;
        System.out.println("p2 = null");
        System.out.println("  → Object now GC candidate (no references)");
        
        // Reference reassignment
        Person p3 = new Person("David", 40);
        Person p4 = new Person("Eva", 28);
        System.out.println("\nCreated p3 and p4");
        
        p3 = p4; // p3 now references p4's object
        System.out.println("p3 = p4");
        System.out.println("  → David's object is now GC candidate");
        System.out.println("  → Eva's object still referenced by p3 and p4");
        
        // Reference goes out of scope
        {
            Person p5 = new Person("Frank", 45);
            System.out.println("\nInside block: created p5");
            // p5 scope ends here
        }
        System.out.println("Exited block with p5");
        System.out.println("  → Frank's object is GC candidate (went out of scope)");
    }
    
    // ===================================================================
    // MAIN METHOD - RUN ALL DEMOS
    // ===================================================================
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║    CHAPTER 2: OBJECTS AND PRIMITIVES - Comprehensive Guide     ║");
        System.out.println("║     References, Immutability, Wrapper Classes, Autoboxing      ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        primitiveVsReferenceDemo();
        stringImmutabilityDemo();
        stringPoolDemo();
        wrapperClassesDemo();
        autoboxingUnboxingDemo();
        objectCreationDemo();
        garbageCollectionDemo();
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("EXAM FOCUS POINTS:");
        System.out.println("=".repeat(70));
        System.out.println("✓ Primitives stored by VALUE, objects by REFERENCE");
        System.out.println("✓ Strings are IMMUTABLE - operations return new String");
        System.out.println("✓ String literals in pool - same literal = same object");
        System.out.println("✓ new String() creates separate heap object (not in pool)");
        System.out.println("✓ Wrapper classes: Integer, Long, Double, Boolean, Character, etc.");
        System.out.println("✓ Autoboxing/Unboxing automatic since Java 5");
        System.out.println("✓ Null unboxing throws NullPointerException");
        System.out.println("✓ Integer cache: -128 to 127 (use .equals() for equality)");
        System.out.println("✓ GC candidates: null references, out of scope, reassignment");
        System.out.println("✓ == compares references, .equals() compares content");
        System.out.println("=".repeat(70));
    }
}
