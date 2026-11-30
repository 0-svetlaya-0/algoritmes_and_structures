package pr24;

public class Client {
    private Chair chair;

    public void setChair(Chair chair) {
        this.chair = chair;
    }

    public void sit() {
        if (chair != null) {
            System.out.println("Клиент использует: " + chair);
        }
    }
}
