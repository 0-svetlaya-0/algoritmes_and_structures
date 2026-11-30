package pr24;

public interface AbstractChairFactory {

    VictorianChair createVictorianChair();

    MagicChair createMagicChair();

    FunctionalChair createFunctionalChair();
}