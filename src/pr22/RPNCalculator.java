package pr22;

public class RPNCalculator {

    public static double evaluate(String expression) {
        Stack stack = new Stack(100);

        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {

                double a = stack.pop();
                double b = stack.pop();

                if (token.equals("+")) {
                    stack.push(b + a);
                } else if (token.equals("-")) {
                    stack.push(b - a);
                } else if (token.equals("*")) {
                    stack.push(b * a);
                } else if (token.equals("/")) {
                    if (a == 0) {
                        throw new RuntimeException("Деление на ноль");
                    }
                    stack.push(b / a);
                }
            } else {
                try {
                    stack.push(Double.parseDouble(token));
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Неверный формат числа: " + token);
                }
            }
        }

        if (stack.getSize() != 1) {
            throw new RuntimeException("Некорректное выражение: в стеке остались лишние числа");
        }

        return stack.pop();
    }

    public static void main(String[] args) {
        System.out.println("Корректные выражения");
        test("2 3 +", 5.0);
        test("2 3 * 4 5 * +", 26.0);
        test("10 2 /", 5.0);
        test("2.5 2 *", 5.0);

        System.out.println("\nЗащита от 'дурака' (обработка ошибок)");

        testError("1 2 + *", "Невозможно удалить, стек пуст");

        testError("10 0 /", "Деление на ноль");

        testError("a b +", "Неверный формат числа: a");

        testError("1 2 3 +", "Некорректное выражение: в стеке остались лишние числа");
    }


    private static void test(String expression, double expected) {
        try {
            double result = evaluate(expression);
            if (Math.abs(result - expected) < 0.0001) {
                System.out.println("успешно: '" + expression + "' = " + result);
            } else {
                System.out.println("ошибка: '" + expression + "' вернул " + result + ", ожидалось " + expected);
            }
        } catch (Exception e) {
            System.out.println("ошибка: '" + expression + "' выбросил исключение: " + e.getMessage());
        }
    }

    private static void testError(String expression, String expectedError) {
        try {
            evaluate(expression);
            System.out.println("ошибка: '" + expression + "' не выбросил ошибку (должен был: " + expectedError + ")");
        } catch (Exception e) {
            if (e.getMessage().equals(expectedError)) {
                System.out.println("успешно: '" + expression + "' корректно поймал ошибку: " + e.getMessage());
            } else {
                System.out.println("ошибка: '" + expression + "' выбросил не ту ошибку: " + e.getMessage());
            }
        }
    }
}
