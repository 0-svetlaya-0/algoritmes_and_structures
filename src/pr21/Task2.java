package pr21;

public class Task2 <T> {
    private T[] array;

    public Task2 (T[] array) {
        this.array = array;
    }

    public void printAll() {
        for (T item : array) {
            System.out.print(item + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        String[] strArr = {"А", "Б", "В"};
        Task2<String> strBox = new Task2<>(strArr);
        System.out.print("Строки: ");
        strBox.printAll();

        Long[] longArr = {100L, 200L, 300L};
        Task2 <Long> longBox = new Task2 <>(longArr);
        System.out.print("Числа (Long): ");
        longBox.printAll();
    }
}