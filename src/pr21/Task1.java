package pr21;
import java.util.ArrayList;

public class Task1 {
    public static <E> ArrayList<E> arrayToList(E[] array) {
        ArrayList<E> list = new ArrayList<>();
        for (E item : array) {
            list.add(item);
        }
        return list;
    }
    public static void main(String[] args) {
        String[] strings = {"Привет", "Мир", "Java"};
        ArrayList<String> stringList = arrayToList(strings);
        System.out.println("Список строк: " + stringList);

        Integer[] numbers = {1, 2, 3, 4, 5};
        ArrayList<Integer> numberList = arrayToList(numbers);
        System.out.println("Список чисел: " + numberList);
    }
}