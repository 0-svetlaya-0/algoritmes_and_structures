package pr19;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Student[] db = {
                new Student("Щеглова П.М.", 4.8),
                new Student("Журавлева С.О.", 4.7),
                new Student("Семенова Я.Р.", 4.5)
        };
        LabClass lab = new LabClass(db);
        Scanner sc = new Scanner(System.in);
        System.out.println("Исходный список");
        lab.printAll();

        System.out.println("\nСортировка по GPA");
        lab.sortByGPA();
        lab.printAll();
        System.out.println("\nПоиск студента");
        while (true) {
            System.out.print("Введите ФИО для поиска (или 'exit'): ");
            String searchName = sc.nextLine();
            if (searchName.equalsIgnoreCase("exit")) break;
            try {
                Student found = lab.findStudent(searchName);
                System.out.println("Найден: " + found);
            } catch (EmptyStringException e) {
                System.out.println("Ошибка ввода: " + e.getMessage());
            } catch (StudentNotFound e) {
                System.out.println("Ошибка поиска: " + e.getMessage());
            }
        }
    }
}