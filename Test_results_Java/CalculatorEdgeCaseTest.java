public class CalculatorEdgeCaseTest {

    private static void assertThrows(Runnable operation, String message) {
        try {
            operation.run();
            throw new AssertionError(message + " | expected exception was not thrown");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static double safeDivide(double a, double b) {
        if (b == 0.0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    private static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        assertThrows(() -> safeDivide(10, 0), "division by zero should throw");
        assertThrows(() -> factorial(-1), "negative factorial should throw");

        System.out.println("CalculatorEdgeCaseTest: OK");
    }
}
