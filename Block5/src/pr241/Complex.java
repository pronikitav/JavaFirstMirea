public class Complex {
    private int real;
    private int image;

    public Complex() {
        this(0, 0);
    }

    public Complex(int real, int image) {
        this.real = real;
        this.image = image;
    }

    public int getReal() {
        return real;
    }

    public int getImage() {
        return image;
    }

    @Override
    public String toString() {
        return real + (image >= 0 ? " + " : " - ") + Math.abs(image) + "i";
    }
}

interface ComplexAbstractFactory {
    Complex createComplex();

    Complex createComplex(int real, int image);
}

class ConcreteFactory implements ComplexAbstractFactory {
    @Override
    public Complex createComplex() {
        return new Complex();
    }

    @Override
    public Complex createComplex(int real, int image) {
        return new Complex(real, image);
    }
}