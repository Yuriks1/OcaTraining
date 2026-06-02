package oca.training.juris;
/**
 * CHAPTER 1: JAVA BASICS
 * 
 * EXAM TOPICS:
 * - Declaring and initializing variables (local, instance, static)
 * - Understanding primitive data types
 * - Literals and escape sequences
 * - Type promotion and casting
 * 
 * EXAM OBJECTIVE: Define the scope of variables, define the structure of a Java class,
 * and write a simple Java program.
 */

public class Ch1_JavaBasics {
    
    // ===================================================================
    // 1.1 PRIMITIVE DATA TYPES
    // ===================================================================
    
    /**
     * Java has 8 primitive data types:
     * 
     * Numeric (whole numbers):
     * - byte:   8-bit,  range -128 to 127
     * - short:  16-bit, range -32,768 to 32,767
     * - int:    32-bit, range -2,147,483,648 to 2,147,483,647 (DEFAULT)
     * - long:   64-bit, range ±9.2 quintillion
     * 
     * Numeric (floating point):
     * - float:  32-bit single precision (requires 'f' suffix)
     * - double: 64-bit double precision (DEFAULT for decimals)
     * 
     * Other:
     * - boolean: true or false (NOT 0 or 1)
     * - char:   16-bit Unicode character (single quotes), range 0 to 65,535
     */
    
    public static void primitiveTypesDemo() {
        System.out.println("\n=== PRIMITIVE TYPES DEMO ===");
        
        // Byte (8-bit) - good for saving memory in large arrays
        byte myByte = 100;
        System.out.println("byte: " + myByte + " (range: -128 to 127)");
        
        // Short (16-bit) - rarely used, between byte and int
        short myShort = 30000;
        System.out.println("short: " + myShort + " (range: -32,768 to 32,767)");
        
        // Int (32-bit) - default for whole numbers
        int myInt = 2147483647; // max value
        System.out.println("int: " + myInt);
        
        // Long (64-bit) - must have 'L' suffix, can be lowercase 'l' but uppercase preferred
        long myLong = 9223372036854775807L; // max value
        System.out.println("long: " + myLong);
        
        // Float (32-bit) - must have 'f' suffix
        float myFloat = 3.14f;
        System.out.println("float: " + myFloat);
        
        // Double (64-bit) - default for decimal numbers
        double myDouble = 3.14159265359;
        System.out.println("double: " + myDouble);
        
        // Boolean - either true or false (NOT numeric)
        boolean myBoolean = true;
        System.out.println("boolean: " + myBoolean);
        
        // Char (16-bit) - single character in single quotes
        char myChar = 'A';
        System.out.println("char: " + myChar);
        
        // Char examples - Unicode
        char euroSign = '\u20AC'; // € symbol
        System.out.println("Unicode char (€): " + euroSign);
    }
    
    // ===================================================================
    // 1.2 VARIABLES AND INITIALIZATION
    // ===================================================================
    
    // Instance variable - class member, initialized to default value
    private int instanceVariable; // initialized to 0
    
    // Static variable - shared across all instances
    static String staticVariable = "I am static";
    
    // Constant - static final (must be initialized)
    static final double PI = 3.14159265359;
    
    public void variablesDemo() {
        System.out.println("\n=== VARIABLES AND SCOPE DEMO ===");
        
        // Local variable - must be initialized before use
        int localVariable;
        // System.out.println(localVariable); // COMPILE ERROR: not initialized
        
        localVariable = 10;
        System.out.println("Local variable: " + localVariable);
        
        // Instance variable auto-initialized
        System.out.println("Instance variable (auto-init to 0): " + instanceVariable);
        System.out.println("Static variable: " + staticVariable);
        System.out.println("Constant: " + PI);
        
        // Scope demo
        {
            int blockVariable = 100;
            System.out.println("Block-scoped variable: " + blockVariable);
            // blockVariable only exists within this block
        }
        // System.out.println(blockVariable); // COMPILE ERROR: out of scope
    }
    
    // ===================================================================
    // 1.3 LITERALS AND NUMBER FORMATS
    // ===================================================================
    
    public static void literalsDemo() {
        System.out.println("\n=== LITERALS AND NUMBER FORMATS ===");
        
        // Integer literals
        int decimal = 100;      // decimal (base 10)
        int hex = 0x64;         // hexadecimal (base 16)
        int octal = 0144;       // octal (base 8)
        int binary = 0b01100100; // binary (base 2) - Java 7+
        System.out.println("All equal to 100: " + decimal + ", " + hex + ", " + octal + ", " + binary);
        
        // Numeric literals with underscores (Java 7+) for readability
        long hugeNumber = 1_000_000_000L; // underscores ignored by compiler
        double pi = 3.14_159_265;
        System.out.println("Big number: " + hugeNumber);
        System.out.println("Pi: " + pi);
        
        // String literals and escape sequences
        String message = "Hello, World!";
        String withNewline = "Line 1\nLine 2";
        String withTab = "Col1\tCol2\tCol3";
        String withBackslash = "C:\\Users\\path\\file.txt";
        String withQuotes = "She said \"Hello\"";
        System.out.println("Message: " + message);
        System.out.println("With newline:\n" + withNewline);
        System.out.println("With tab:\n" + withTab);
        System.out.println("With backslash: " + withBackslash);
        System.out.println("With quotes: " + withQuotes);
        
        // Character literals
        char newline = '\n';
        char tab = '\t';
        char backspace = '\b';
        char carriage = '\r';
        System.out.println("Special chars work: tab=" + tab + " backspace=" + backspace);
    }
    
    // ===================================================================
    // 1.4 TYPE PROMOTION (AUTOMATIC)
    // ===================================================================
    
    /**
     * Type Promotion Rules (when no explicit cast):
     * 1. byte, short, char promoted to int
     * 2. Larger type wins in mixed operations
     * 3. Operations on byte/short/char result in int
     * 4. Operations with double promote entire result to double
     * 
     * Promotion Order: byte < short < int < long < float < double
     * (char promoted to int, sits with short)
     */
    
    public static void typePromotionDemo() {
        System.out.println("\n=== TYPE PROMOTION (AUTOMATIC) ===");
        
        byte b = 10;
        short s = 20;
        int i = 30;
        long l = 40L;
        float f = 50.5f;
        double d = 60.6;
        
        // byte + short = int (both promoted)
        int result1 = b + s;
        System.out.println("byte + short = int: " + result1);
        
        // int + long = long
        long result2 = i + l;
        System.out.println("int + long = long: " + result2);
        
        // float + double = double
        double result3 = f + d;
        System.out.println("float + double = double: " + result3);
        
        // Important: byte/short/char in operations become int
        byte x = 5;
        byte y = 10;
        // byte z = x + y; // COMPILE ERROR: result is int, not byte
        int z = x + y;    // CORRECT
        System.out.println("byte + byte = int: " + z);
        
        // Unary operators don't cause promotion
        byte incremented = (byte)(x + 1); // Must cast back to byte
        System.out.println("Incremented byte (with cast): " + incremented);
    }
    
    // ===================================================================
    // 1.5 EXPLICIT CASTING
    // ===================================================================
    
    /**
     * Casting Rules:
     * - Can cast between primitives (except boolean)
     * - Casting boolean or from/to boolean = COMPILE ERROR
     * - Narrowing cast (large to small) may lose data, requires explicit cast
     * - Widening cast (small to large) is safe, implicit
     * - Unary operators (++, --) can cause unexpected type changes
     */
    
    public static void explicitCastingDemo() {
        System.out.println("\n=== EXPLICIT CASTING ===");
        
        // Widening (safe, implicit)
        int myInt = 100;
        double myDouble = myInt; // implicit cast, no data loss
        System.out.println("Implicit widening: int to double = " + myDouble);
        
        // Narrowing (dangerous, requires explicit cast)
        double largeDouble = 300.75;
        int smallInt = (int) largeDouble; // explicit cast, LOSES decimal part
        System.out.println("Explicit narrowing: double to int = " + smallInt + " (lost .75)");
        
        // Example of loss in narrowing
        int bigInt = 300;
        byte smallByte = (byte) bigInt; // data loss: 256 + 44 = 300, stored as 44
        System.out.println("int 300 cast to byte = " + smallByte + " (overflow)");
        
        // Casting in expressions
        double d = 15.7;
        int result = (int) d + (int) 2.5; // each cast separately
        System.out.println("(int)15.7 + (int)2.5 = " + result); // 15 + 2 = 17
        
        // Important: Casting doesn't change original variable
        int original = 50;
        double converted = original; // widening
        System.out.println("Original int: " + original + ", Converted to double: " + converted);
    }
    
        
    // ===================================================================
    // MAIN METHOD - RUN ALL DEMOS
    // ===================================================================
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║      CHAPTER 1: JAVA BASICS - Comprehensive Guide              ║");
        System.out.println("║  Primitive Types, Variables, Initialization, Casting           ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        // Run all demonstrations
        primitiveTypesDemo();
        
        Ch1_JavaBasics basics = new Ch1_JavaBasics();
        basics.variablesDemo();
        
        literalsDemo();
        typePromotionDemo();
        explicitCastingDemo();
        
        // Exam Focus Summary
        System.out.println("\n" + "=".repeat(70));
        System.out.println("EXAM FOCUS POINTS:");
        System.out.println("=".repeat(70));
        System.out.println("✓ 8 primitive types: byte, short, int, long, float, double, boolean, char");
        System.out.println("✓ Local variables MUST be initialized before use");
        System.out.println("✓ Instance variables initialized to default (0, false, null)");
        System.out.println("✓ Integer literals default to int, floating point to double");
        System.out.println("✓ Long requires 'L' suffix, float requires 'f' suffix");
        System.out.println("✓ Type promotion: byte/short/char -> int -> long -> float -> double");
        System.out.println("✓ Narrowing cast requires explicit (type) cast, may lose data");
        System.out.println("✓ Widening cast is implicit and safe");
        System.out.println("✓ Cannot cast to/from boolean");
        System.out.println("=".repeat(70));
    }
}
