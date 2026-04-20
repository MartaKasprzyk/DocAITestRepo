import java.util.ArrayDeque;
import java.util.Deque;

public class CalculatorRpnTest {

    private static void assertEquals(double expected, double actual, double epsilon, String message) {
        if (Math.abs(expected - actual) > epsilon) {
            throw new AssertionError(message + " | expected=" + expected + ", actual=" + actual);
        }
    }

    private static double evaluateRpn(String expression) {
        Deque<Double> stack = new ArrayDeque<>();
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            switch (token) {
                case "+" -> stack.push(stack.pop() + stack.pop());
                case "-" -> {
                    double b = stack.pop();
                    double a = stack.pop();
                    stack.push(a - b);
                }
                case "*" -> stack.push(stack.pop() * stack.pop());
                case "/" -> {
                    double b = stack.pop();
                    double a = stack.pop();
                    stack.push(a / b);
                }
                default -> stack.push(Double.valueOf(token));
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {
        assertEquals(14.0, evaluateRpn("3 4 + 2 *"), 1e-9, "RPN test failed");
        assertEquals(2.3333333333, evaluateRpn("10 3 / 1 -"), 1e-9, "RPN test failed");

        System.out.println("CalculatorRpnTest: OK");
    }
}
