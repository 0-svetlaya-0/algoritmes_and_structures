package pr24;

public class Main {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();

        Complex number1 = factory.createComplex();
        Complex number2 = factory.createComplex(5, 3);
        Complex number3 = factory.createComplex(7, 4);

        System.out.println("Первое число: " + number1);
        System.out.println("Второе число: " + number2);
        System.out.println("Третье число: " + number3);

        System.out.println("Действительная часть для второго числа: "
                + number2.getReal());

        System.out.println("Мнимая часть для второго числа: "
                + number2.getImage());
    }
}