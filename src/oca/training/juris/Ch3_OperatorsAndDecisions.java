package oca.training.juris;
/**
 * CHAPTER 3: USING OPERATORS AND DECISION CONSTRUCTS
 * 
 * EXAM TOPICS:
 * - Arithmetic operators (+, -, *, /, %, ++, --)
 * - Logical operators (&, |, ^, !, &&, ||)
 * - Relational operators (<, >, <=, >=, ==, !=)
 * - Bitwise operators (&, |, ^, ~, <<, >>, >>>)
 * - Ternary operator (? :)
 * - if-else statements
 * - switch statements
 * - Operator precedence
 * - Short-circuit evaluation
 * 
 * EXAM OBJECTIVE: Use operators to create expressions and use decision constructs
 */

public class Ch3_OperatorsAndDecisions {
    
    // ===================================================================
    // 3.1 ARITHMETIC OPERATORS
    // ===================================================================
    
    /**
     * Arithmetic Operators:
     * + : Addition
     * - : Subtraction
     * * : Multiplication
     * / : Division (integer division if both operands int)
     * % : Modulo (remainder)
     * ++ : Increment (pre: ++i, post: i++)
     * -- : Decrement (pre: --i, post: i--)
     */
    
    public static void arithmeticOperatorsDemo() {
        System.out.println("\n=== ARITHMETIC OPERATORS ===");
        
        int a = 10;
        int b = 3;
        
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b)); // integer division = 3
        System.out.println("a % b = " + (a % b)); // remainder = 1
        
        // Pre vs Post increment
        int x = 5;
        System.out.println("\nIncrement/Decrement:");
        System.out.println("x = " + x);
        System.out.println("++x = " + (++x) + " (pre-increment, then return)");
        System.out.println("x = " + x);
        System.out.println("x++ = " + (x++) + " (return, then increment)");
        System.out.println("x = " + x);
        
        // Division by zero
        try {
            int result = 10 / 0; // ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("  ⚠ Division by zero throws ArithmeticException");
        }
        
        // Floating point division
        double d1 = 10.0;
        double d2 = 3.0;
        System.out.println("\nFloating point: " + d1 + " / " + d2 + " = " + (d1 / d2));
        
        // Integer division with floats
        int i1 = 10;
        int i2 = 3;
        double result = (double) i1 / i2; // cast to double first
        System.out.println("Proper division cast: (double)10 / 3 = " + result);
    }
    
    // ===================================================================
    // 3.2 RELATIONAL OPERATORS
    // ===================================================================
    
    /**
     * Relational Operators (return boolean):
     * < : Less than
     * > : Greater than
     * <= : Less than or equal
     * >= : Greater than or equal
     * == : Equality
     * != : Inequality
     */
    
    public static void relationalOperatorsDemo() {
        System.out.println("\n=== RELATIONAL OPERATORS ===");
        
        int x = 10;
        int y = 20;
        
        System.out.println("x = " + x + ", y = " + y);
        System.out.println("x < y: " + (x < y));   // true
        System.out.println("x > y: " + (x > y));   // false
        System.out.println("x <= y: " + (x <= y)); // true
        System.out.println("x >= y: " + (x >= y)); // false
        System.out.println("x == y: " + (x == y)); // false
        System.out.println("x != y: " + (x != y)); // true
        
        // With objects
        String s1 = "hello";
        String s2 = "hello";
        String s3 = new String("hello");
        
        System.out.println("\nWith Strings:");
        System.out.println("s1 == s2: " + (s1 == s2)); // true (same reference)
        System.out.println("s1 == s3: " + (s1 == s3)); // false (different objects)
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true (same content)
    }
    
    // ===================================================================
    // 3.3 LOGICAL OPERATORS
    // ===================================================================
    
    /**
     * Logical Operators:
     * & : Logical AND (non-short-circuit, evaluates both)
     * | : Logical OR (non-short-circuit, evaluates both)
     * ^ : Logical XOR (exclusive OR)
     * ! : Logical NOT
     * && : Conditional AND (short-circuit)
     * || : Conditional OR (short-circuit)
     * 
     * Short-circuit means: if result determined, right side not evaluated
     */
    
    public static void logicalOperatorsDemo() {
        System.out.println("\n=== LOGICAL OPERATORS ===");
        
        boolean a = true;
        boolean b = false;
        
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a & b: " + (a & b));   // false (AND)
        System.out.println("a | b: " + (a | b));   // true (OR)
        System.out.println("a ^ b: " + (a ^ b));   // true (XOR - different values)
        System.out.println("!a: " + (!a));         // false (NOT)
        System.out.println("a && b: " + (a && b)); // false (AND)
        System.out.println("a || b: " + (a || b)); // true (OR)
        
        // Short-circuit evaluation
        System.out.println("\nShort-circuit Evaluation:");
        
        int x = 5;
        // && short-circuit: if first false, second not evaluated
        boolean result1 = (x > 10) && (++x > 6); // first false, so ++x NOT executed
        System.out.println("After (x > 10) && (++x > 6): x = " + x + " (not incremented)");
        
        // Resets for next test
        x = 5;
        // || short-circuit: if first true, second not evaluated
        boolean result2 = (x > 0) || (++x > 6); // first true, so ++x NOT executed
        System.out.println("After (x > 0) || (++x > 6): x = " + x + " (not incremented)");
        
        // Non-short-circuit: both always evaluated
        x = 5;
        boolean result3 = (x > 10) & (++x > 6); // first false but ++x STILL executed
        System.out.println("After (x > 10) & (++x > 6): x = " + x + " (was incremented)");
    }
    
    // ===================================================================
    // 3.4 BITWISE OPERATORS
    // ===================================================================
    
    /**
     * Bitwise Operators (work on binary representations):
     * & : Bitwise AND
     * | : Bitwise OR
     * ^ : Bitwise XOR
     * ~ : Bitwise NOT (complement)
     * << : Left shift (multiply by 2^n)
     * >> : Right shift (divide by 2^n, sign extends)
     * >>> : Unsigned right shift (no sign extension)
     */
    
    public static void bitwiseOperatorsDemo() {
        System.out.println("\n=== BITWISE OPERATORS ===");
        
        int a = 5;     // binary: 0101
        int b = 3;     // binary: 0011
        
        System.out.println("a = " + a + " (binary: " + Integer.toBinaryString(a) + ")");
        System.out.println("b = " + b + " (binary: " + Integer.toBinaryString(b) + ")");
        System.out.println("a & b = " + (a & b) + " (binary: " + Integer.toBinaryString(a & b) + ")");
        System.out.println("a | b = " + (a | b) + " (binary: " + Integer.toBinaryString(a | b) + ")");
        System.out.println("a ^ b = " + (a ^ b) + " (binary: " + Integer.toBinaryString(a ^ b) + ")");
        System.out.println("~a = " + (~a) + " (binary: " + Integer.toBinaryString(~a) + ")");
        
        // Shift operators
        int num = 8;   // binary: 1000
        System.out.println("\nShift Operators (num = " + num + "):");
        System.out.println("num << 1 = " + (num << 1) + " (multiply by 2)");
        System.out.println("num >> 1 = " + (num >> 1) + " (divide by 2)");
        System.out.println("num << 2 = " + (num << 2) + " (multiply by 4)");
        
        // Negative number right shift
        int negative = -8;
        System.out.println("\nNegative number right shift:");
        System.out.println("-8 >> 1 = " + (negative >> 1) + " (sign extends)");
        System.out.println("-8 >>> 1 = " + (negative >>> 1) + " (no sign extend)");
    }
    
    // ===================================================================
    // 3.5 TERNARY OPERATOR
    // ===================================================================
    
    /**
     * Ternary Operator:
     * condition ? valueIfTrue : valueIfFalse
     * 
     * Only operator with 3 operands
     * Right-associative (right side evaluated first if nested)
     */
    
    public static void ternaryOperatorDemo() {
        System.out.println("\n=== TERNARY OPERATOR ===");
        
        int age = 20;
        String status = age >= 18 ? "Adult" : "Minor";
        System.out.println("Age " + age + ": " + status);
        
        // Nested ternary (avoid complex nesting)
        int score = 85;
        String grade = score >= 90 ? "A" :
                      score >= 80 ? "B" :
                      score >= 70 ? "C" :
                      score >= 60 ? "D" : "F";
        System.out.println("Score " + score + ": Grade " + grade);
        
        // Used in assignments
        int x = 10;
        int y = 20;
        int max = x > y ? x : y;
        System.out.println("Max of " + x + " and " + y + " is " + max);
        
        // Common mistake - types must be compatible
        String result = true ? "Yes" : "No";
        System.out.println("Result: " + result);
    }
    
    // ===================================================================
    // 3.6 IF-ELSE STATEMENTS
    // ===================================================================
    
    public static void ifElseDemo() {
        System.out.println("\n=== IF-ELSE STATEMENTS ===");
        
        int temperature = 25;
        
        // Simple if
        if (temperature > 30) {
            System.out.println("It's hot!");
        }
        
        // if-else
        if (temperature > 30) {
            System.out.println("It's hot!");
        } else {
            System.out.println("It's not hot.");
        }
        
        // if-else if-else
        if (temperature > 30) {
            System.out.println("Hot");
        } else if (temperature > 20) {
            System.out.println("Warm");
        } else if (temperature > 10) {
            System.out.println("Cool");
        } else {
            System.out.println("Cold");
        }
        
        // Without braces (single statement)
        int x = 5;
        if (x > 0) System.out.println("Positive");
        
        // Nested if
        int score = 85;
        if (score >= 60) {
            if (score >= 90) {
                System.out.println("Grade A");
            } else if (score >= 80) {
                System.out.println("Grade B");
            } else {
                System.out.println("Grade C");
            }
        } else {
            System.out.println("Failed");
        }
    }
    
    // ===================================================================
    // 3.7 SWITCH STATEMENTS
    // ===================================================================
    
    /**
     * Switch Statement:
     * - Evaluates expression once, compares against multiple cases
     * - case values must be compile-time constants
     * - Allowed types: int, byte, short, char, String (Java 7+), enum
     * - break exits switch (fallthrough without break)
     * - default is optional, acts like else
     */
    
    public static void switchDemo() {
        System.out.println("\n=== SWITCH STATEMENTS ===");
        
        int day = 3;
        String dayName;
        
        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
        }
        System.out.println("Day " + day + " is " + dayName);
        
        // Switch with string (Java 7+)
        String fruit = "apple";
        int servings;
        
        switch (fruit) {
            case "apple":
                servings = 2;
                break;
            case "banana":
                servings = 1;
                break;
            default:
                servings = 0;
        }
        System.out.println("Servings of " + fruit + ": " + servings);
        
        // Fallthrough behavior (no break)
        int number = 2;
        System.out.println("\nFallthrough (no break):");
        switch (number) {
            case 1:
                System.out.println("One");
            case 2:
                System.out.println("Two");
            case 3:
                System.out.println("Three");
            default:
                System.out.println("Other");
        }
        System.out.println("  → Prints 'Two', 'Three', 'Other' (all execute without break)");
    }
    
    // ===================================================================
    // 3.8 OPERATOR PRECEDENCE
    // ===================================================================
    
    /**
     * Operator Precedence (highest to lowest):
     * 1. () [] . (parentheses, arrays, member access)
     * 2. ++ -- + - ! (unary operators)
     * 3. * / % (multiplicative)
     * 4. + - (additive)
     * 5. << >> >>> (shift)
     * 6. < > <= >= instanceof (relational)
     * 7. == != (equality)
     * 8. & (bitwise AND)
     * 9. ^ (bitwise XOR)
     * 10. | (bitwise OR)
     * 11. && (logical AND)
     * 12. || (logical OR)
     * 13. ?: (ternary)
     * 14. = += -= *= /= %= (assignment)
     */
    
    public static void operatorPrecedenceDemo() {
        System.out.println("\n=== OPERATOR PRECEDENCE ===");
        
        int x = 2 + 3 * 4; // * before +
        System.out.println("2 + 3 * 4 = " + x); // 14, not 20
        
        int y = (2 + 3) * 4; // parentheses first
        System.out.println("(2 + 3) * 4 = " + y); // 20
        
        boolean result = 5 > 3 && 2 < 4 || 10 == 20;
        System.out.println("5 > 3 && 2 < 4 || 10 == 20 = " + result);
        System.out.println("  → Relational > comparative > logical && > logical ||");
        
        int a = 5;
        int b = a++ + ++a; // ++ has precedence
        System.out.println("Post vs pre increment precedence affects result");
    }
    
    // ===================================================================
    // MAIN METHOD
    // ===================================================================
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║  CHAPTER 3: OPERATORS AND DECISION CONSTRUCTS - Comprehensive  ║");
        System.out.println("║     All Operators, If-Else, Switch, Precedence                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        arithmeticOperatorsDemo();
        relationalOperatorsDemo();
        logicalOperatorsDemo();
        bitwiseOperatorsDemo();
        ternaryOperatorDemo();
        ifElseDemo();
        switchDemo();
        operatorPrecedenceDemo();
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("EXAM FOCUS POINTS:");
        System.out.println("=".repeat(70));
        System.out.println("✓ Arithmetic: +, -, *, /, %, ++, --");
        System.out.println("✓ Pre (++i) vs Post (i++) increment matters in expressions");
        System.out.println("✓ Division by zero throws ArithmeticException");
        System.out.println("✓ Short-circuit: && and || don't evaluate right if result known");
        System.out.println("✓ Non-short-circuit: & and | always evaluate both sides");
        System.out.println("✓ Ternary: condition ? true : false");
        System.out.println("✓ Switch cases: int, byte, short, char, String, enum");
        System.out.println("✓ switch fallthrough without break");
        System.out.println("✓ Operator precedence: () [] . > ++ -- > * / % > + -");
        System.out.println("✓ instanceof, relational > logical AND > logical OR");
        System.out.println("=".repeat(70));
    }
}
