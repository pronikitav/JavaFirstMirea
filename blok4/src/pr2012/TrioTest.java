package Pr20;

public class TrioTest {
    public static void main(String[] args) {
        Trio<String, Integer, Double> t1 = new Trio<>("Привет", 42, 3.14);
        System.out.println(t1.getFirst());
        System.out.println(t1.getSecond());
        System.out.println(t1.getThird());
        t1.printClassNames();

        Trio<Boolean, Character, Long> t2 = new Trio<>(true, 'x', 100L);
        System.out.println(t2.getFirst() + " " + t2.getSecond() + " " + t2.getThird());
        t2.printClassNames();
    }
}