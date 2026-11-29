package pr20;

public class ThreeParams<T, V, K> {
    private T varT;
    private V varV;
    private K varK;
    public ThreeParams(T varT, V varV, K varK) {
        this.varT = varT;
        this.varV = varV;
        this.varK = varK;
    }
    public T getVarT() { return varT; }
    public V getVarV() { return varV; }
    public K getVarK() { return varK; }

    public void printClassNames() {

        System.out.println("Тип T: " + varT.getClass().getSimpleName());
        System.out.println("Тип V: " + varV.getClass().getSimpleName());
        System.out.println("Тип K: " + varK.getClass().getSimpleName());
    }
    public static void main(String[] args) {
        ThreeParams<String, Integer, Double> obj = new ThreeParams<>("Привет", 100, 3.14);
        obj.printClassNames();
    }
}