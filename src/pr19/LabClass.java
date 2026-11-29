package pr19;


public class LabClass {
    private Student[] students;
    public LabClass(Student[] students) {
        this.students = students;
    }

    public void sortByGPA() {
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - i - 1; j++) {
                if (students[j].getGpa() < students[j + 1].getGpa()) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
        System.out.println("Список студентов отсортирован по GPA");
    }

    public Student findStudent(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new EmptyStringException("ФИО не может быть пустым");
        }

        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }

        throw new StudentNotFound("Студент с ФИО '" + name + "' не найден");
    }
    public void printAll() {
        for (Student s : students) {
            System.out.println(s);
        }
    }
}