package pr20;
import java.io.Serializable;

public class BoundedParams<T extends Comparable<T>, V extends Animal & Serializable, K extends Number> {
    private T varT;
    private V varV;
    private K varK;
    public BoundedParams(T varT, V varV, K varK) {
        this.varT = varT;
        this.varV = varV;
        this.varK = varK;
    }

    public void printClassNames() {
        System.out.println("Тип T: " + varT.getClass().getSimpleName());
        System.out.println("Тип V: " + varV.getClass().getSimpleName());
        System.out.println("Тип K: " + varK.getClass().getSimpleName());
    }

    public static void main(String[] args) {
        class Dog extends Animal {
            public Dog(String name) { super(name); }
        }

        BoundedParams<String, Dog, Integer> obj = new BoundedParams<>("Тест", new Dog("Барик"), 42);
        System.out.println("Значения: " + obj.varT + ", " + obj.varV + ", " + obj.varK);
        obj.printClassNames();
    }
}