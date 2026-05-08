// Simple test runner for beginners (without JUnit)
public class SimpleTestRunner {
    private static Calculator calculator = new Calculator();
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== Calculator Tests ===\n");

        testAdd();
        testSubtract();
        testMultiply();
        testDivide();
        testDivideByZero();
        testIsEven();

        System.out.println("\n=== Results ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }

    private static void testAdd() {
        System.out.println("Testing add()...");
        check(calculator.add(2, 3) == 5, "add(2, 3) should be 5");
        check(calculator.add(-1, 1) == 0, "add(-1, 1) should be 0");
        check(calculator.add(-2, -3) == -5, "add(-2, -3) should be -5");
    }

    private static void testSubtract() {
        System.out.println("Testing subtract()...");
        check(calculator.subtract(3, 2) == 1, "subtract(3, 2) should be 1");
        check(calculator.subtract(-1, 1) == -2, "subtract(-1, 1) should be -2");
        check(calculator.subtract(5, 5) == 0, "subtract(5, 5) should be 0");
    }

    private static void testMultiply() {
        System.out.println("Testing multiply()...");
        check(calculator.multiply(2, 3) == 6, "multiply(2, 3) should be 6");
        check(calculator.multiply(-2, 3) == -6, "multiply(-2, 3) should be -6");
        check(calculator.multiply(0, 5) == 0, "multiply(0, 5) should be 0");
    }

    private static void testDivide() {
        System.out.println("Testing divide()...");
        check(Math.abs(calculator.divide(6, 3) - 2.0) < 0.001, "divide(6, 3) should be 2.0");
        check(Math.abs(calculator.divide(5, 2) - 2.5) < 0.001, "divide(5, 2) should be 2.5");
    }

    private static void testDivideByZero() {
        System.out.println("Testing divide by zero...");
        try {
            calculator.divide(5, 0);
            check(false, "divide(5, 0) should throw exception");
        } catch (IllegalArgumentException e) {
            check(true, "divide(5, 0) correctly threw exception");
        }
    }

    private static void testIsEven() {
        System.out.println("Testing isEven()...");
        check(calculator.isEven(2), "isEven(2) should be true");
        check(calculator.isEven(0), "isEven(0) should be true");
        check(!calculator.isEven(1), "isEven(1) should be false");
        check(!calculator.isEven(-1), "isEven(-1) should be false");
    }

    private static void check(boolean condition, String message) {
        if (condition) {
            System.out.println("✓ PASS: " + message);
            passed++;
        } else {
            System.out.println("✗ FAIL: " + message);
            failed++;
        }
    }
}
