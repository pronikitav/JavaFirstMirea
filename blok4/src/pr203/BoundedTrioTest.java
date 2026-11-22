package Pr20;

public class BoundedTrioTest {
    public static void main(String[] args) {
        BoundedTrio<String, Cat, Integer> t1 = new BoundedTrio<>("abc", new Cat("Мурка"), 5);
        System.out.println(t1.getFirst() + " " + t1.getSecond() + " " + t1.getThird());
        System.out.println("Сравнение abc и abd: " + t1.compareFirst("abd"));
        System.out.println("Имя животного: " + t1.getAnimalName());
        System.out.println("Третье как double: " + t1.getThirdAsDouble());
        t1.printClassNames();

        BoundedTrio<Integer, Dog, Double> t2 = new BoundedTrio<>(10, new Dog("Бобик"), 2.5);
        System.out.println(t2.getFirst() + " " + t2.getSecond() + " " + t2.getThird());
        System.out.println("Сравнение 10 и 3: " + t2.compareFirst(3));
        t2.printClassNames();
    }
}