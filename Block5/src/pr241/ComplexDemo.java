public class ComplexDemo {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();
        Complex zero = factory.createComplex();
        Complex z = factory.createComplex(3, -4);
        System.out.println(zero);
        System.out.println(z);
    }
}