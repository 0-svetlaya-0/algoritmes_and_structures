package pr21;

public class Task3 {
    public static <T> T getElementByIndex(T[] array, int index) {
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException("Неверный индекс: " + index);
        }
        return array[index];
    }
    public static void main(String[] args) {
        String[] names = {"Полина", "Света", "Виктор"};
        Integer[] numbers = {10, 20, 30};
        Double[] doubles = {1.1, 2.2, 3.3};

        String name = getElementByIndex(names, 0);
        Integer num = getElementByIndex(numbers, 1);
        Double dbl = getElementByIndex(doubles, 2);

        System.out.println("Элемент строк: " + name);
        System.out.println("Элемент чисел: " + num);
        System.out.println("Элемент дробей: " + dbl);
    }
}