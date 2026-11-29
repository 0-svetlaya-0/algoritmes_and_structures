package pr21;
import java.util.ArrayList;
import java.util.List;

public class Task4 {
    public static <T> List<T> saveCatalogToList(T[] catalog) {
        List<T> list = new ArrayList<>();
        for (T item : catalog) {
            list.add(item);
        }
        return list;
    }
    public static void main(String[] args) {

        String[] catalog = {
                "Книга 1: Война и мир",
                "Книга 2: Преступление и наказание",
                "Книга 3: Мастер и Маргарита",
                "Книга 4: Евгений Онегин",
                "Книга 5: Отцы и дети",
                "Книга 6: Мертвые души",
                "Книга 7: Герой нашего времени"
        };
        List<String> catalogList = saveCatalogToList(catalog);

        System.out.println("Первые 5 элементов каталога:");
        for (int i = 0; i < 5; i++) {
            if (i < catalogList.size()) {
                System.out.println((i + 1) + ". " + catalogList.get(i));
            }
        }
    }
}