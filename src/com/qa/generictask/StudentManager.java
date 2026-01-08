package com.qa.generictask;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class StudentManager {

    private HashMap<String, Student<? extends Number>> students;

    public StudentManager() {
        students = new HashMap<>();
    }

    public void addStudent(Student<? extends Number> student) {
        students.put(student.getName(), student);
    }

    public double calculateAverage(Student<? extends Number> student) {
        double sum = 0;
        for (Number grade : student.getGrades()) {
            sum += grade.doubleValue();
        }
        return sum / student.getGrades().size();
    }

    public List<Student<? extends Number>> getStudentsAbove(double threshold) {
        List<Student<? extends Number>> result = new ArrayList<>();

        for (Student<? extends Number> student : students.values()) {
            if (calculateAverage(student) > threshold) {
                result.add(student);
            }
        }
        return result;
    }
}
