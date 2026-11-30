package pr24;

public class MainChair {
    public static void main(String[] args) {
        ChairFactory factory = new ChairFactory();
        VictorianChair vChair = factory.createVictorianChair();
        MagicChair mChair = factory.createMagicChair();
        FunctionalChair fChair = factory.createFunctionalChair();

        System.out.println("Созданные стулья:");
        System.out.println(vChair);
        System.out.println(mChair);
        System.out.println(fChair);
        System.out.println();
        System.out.println("Возраст викторианского стула: "
                + vChair.getAge());
        mChair.doMagic();
        System.out.println("Результат сложения (функциональный стул): "
                + fChair.sum(5, 7));
        System.out.println();

        Client client = new Client();
        client.setChair(vChair);
        client.sit();
        client.setChair(mChair);
        client.sit();
        client.setChair(fChair);
        client.sit();
    }
}