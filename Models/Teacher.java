package Models;

import java.util.List;

public class Teacher extends Employee {
    private TeachPositions positions;
    private List<Course> lessons;
    private boolean partTime;
    private String levelOfEdu;
    private int experience;

    public void attendanceCheck() {}

    public void markGrade(Student student, Course course, Grade grade) {}

    public void reportStudent(Student student, Comment comment) {}

    public List<Student> studentList() {
        return null;
    }

    public void sendMessage(Employee employee, Message message) {}

    public void infoAbStudent(Student student) {}
}
