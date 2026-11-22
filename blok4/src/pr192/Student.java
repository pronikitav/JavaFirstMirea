package Pr19;

public class Student {
    private String name;
    private double gpa;

    public Student(String name, double gpa) throws EmptyStringException {
        if (name == null || name.trim().isEmpty()) {
            throw new EmptyStringException("ФИО студента не может быть пустым");
        }
        this.name = name.trim();
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    public String toString() {
        return name + ", средний балл " + gpa;
    }
}