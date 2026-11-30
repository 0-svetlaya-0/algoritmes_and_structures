package pr24;

public class MagicChair implements Chair {
    public void doMagic() {
        System.out.println("Магический стул выполняет волшебство");
    }
    @Override
    public String toString() {
        return "Магический стул";
    }
}