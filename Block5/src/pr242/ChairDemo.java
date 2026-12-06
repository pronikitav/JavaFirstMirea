class Client {
    private Chair chair;

    public void setChair(Chair chair) {
        this.chair = chair;
    }

    public void sit() {
        if (chair == null) {
            System.out.println("Клиенту не на чем сидеть");
            return;
        }
        System.out.println("Клиент сел на стул: " + chair.getClass().getSimpleName());
    }
}

public class ChairDemo {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        VictorianChair victorian = factory.createVictorianChair();
        MagicChair magic = factory.createMagicanChair();
        FunctionalChair functional = factory.createFunctionalChair();

        Client client = new Client();
        client.sit();

        client.setChair(victorian);
        client.sit();
        System.out.println("Возраст стула: " + victorian.getAge());

        client.setChair(magic);
        client.sit();
        magic.doMagic();

        client.setChair(functional);
        client.sit();
        System.out.println("2 + 3 = " + functional.sum(2, 3));
    }
}