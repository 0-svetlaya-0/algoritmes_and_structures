package pr20;

public class Calculator {
    public static <N extends Number> double sum(N a, N b) {
        return a.doubleValue() + b.doubleValue();
    }

    public static <N extends Number> double multiply(N a, N b) {
        return a.doubleValue() * b.doubleValue();
    }

    public static <N extends Number> double divide(N a, N b) {
        return a.doubleValue() / b.doubleValue();
    }

    public static <N extends Number> double subtraction(N a, N b) {
        return a.doubleValue() - b.doubleValue();
    }
    public static void main(String[] args) {
        System.out.println("Калькулятор");
        System.out.println("Сумма (5 + 2.5) = " + sum(5, 2.5));
        System.out.println("Умножение (5 * 2.5) = " + multiply(5, 2.5));
        System.out.println("Вычитание (5 - 2.5) = " + subtraction(5, 2.5));
        System.out.println("Деление (5 / 2.5) = " + divide(5, 2.5));

        System.out.println("\n Min Max");
        Integer[] nums = {5, 2, 4, 3, 7};
        MinMax<Integer> m1 = new MinMax<>(nums);
        System.out.println("Числа: Min = " + m1.getMin() + ", Max = " + m1.getMax());

        Double[] doubles = {2.5, 1.1, 9.99, 3.13};
        MinMax<Double> m2 = new MinMax<>(doubles);
        System.out.println("Дробные: Min = " + m2.getMin() + ", Max = " + m2.getMax());
    }
}