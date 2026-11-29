package pr20;

public class MinMax<T extends Number> {
    private T[] array;
    public MinMax(T[] array) {
        this.array = array;
    }
    public T getMin() {
        T min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].doubleValue() < min.doubleValue()) {
                min = array[i];
            }
        }
        return min;
    }
    public T getMax() {
        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].doubleValue() > max.doubleValue()) {
                max = array[i];
            }
        }
        return max;
    }
}