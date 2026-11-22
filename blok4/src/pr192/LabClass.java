package Pr19;

import java.util.ArrayList;

public class LabClass {
    private ArrayList<Student> students = new ArrayList<>();

    public void add(Student s) {
        students.add(s);
    }

    public Student findByName(String name) throws EmptyStringException, StudentNotFoundException {
        if (name == null || name.trim().isEmpty()) {
            throw new EmptyStringException("Строка поиска пустая");
        }
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getName().equalsIgnoreCase(name.trim())) {
                return students.get(i);
            }
        }
        throw new StudentNotFoundException("Студент не найден: " + name.trim());
    }

    public void sortByGpa() {
        for (int i = 0; i < students.size() - 1; i++) {
            for (int j = 0; j < students.size() - 1 - i; j++) {
                if (students.get(j).getGpa() < students.get(j + 1).getGpa()) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
}