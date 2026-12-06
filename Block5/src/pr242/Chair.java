public interface Chair {
}

class VictorianChair implements Chair {
    private int age;

    public VictorianChair(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

class MagicChair implements Chair {
    public void doMagic() {
        System.out.println("Магический стул творит магию!");
    }
}

class FunctionalChair implements Chair {
    public int sum(int a, int b) {
        return a + b;
    }
}