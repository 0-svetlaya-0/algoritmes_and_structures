package pr19;
import java.util.Scanner;

public class Client {
    private String fullName;
    private String inn;

    public Client(String fullName, String inn) throws InvalidINN {
        this.fullName = fullName;

        if (inn == null || !inn.matches("\\d{10}|\\d{12}")) {
            throw new InvalidINN("Недействительный ИНН для клиента: " + fullName);
        }
        this.inn = inn;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите ФИО: ");
        String name = sc.nextLine();

        System.out.print("Введите ИНН (10 или 12 цифр): ");
        String inn = sc.nextLine();

        try {
            Client client = new Client(name, inn);
            System.out.println("Покупка успешна для: " + name);
        } catch (InvalidINN e) {
            System.out.println("Ошибка: " + e.getMessage());
            System.out.println("Покупка отменена.");
        }
    }
}