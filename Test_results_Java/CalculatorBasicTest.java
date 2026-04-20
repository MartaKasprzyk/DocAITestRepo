public class CalculatorBasicTest {

    private static void assertEquals(double expected, double actual, double epsilon, String message) {
        if (Math.abs(expected - actual) > epsilon) {
            throw new AssertionError(message + " | expected=" + expected + ", actual=" + actual);
        }
    }

    public static void main(String[] args) {
        assertEquals(12.0, 5 + 7, 1e-9, "addition failed");
        assertEquals(3.0, 10 - 7, 1e-9, "subtraction failed");
        assertEquals(21.0, 3 * 7, 1e-9, "multiplication failed");
        assertEquals(5.0, 10.0 / 2.0, 1e-9, "division failed");

        System.out.println("CalculatorBasicTest: OK");
    }
}
