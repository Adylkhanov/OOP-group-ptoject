package Models;

import java.time.LocalDateTime;


public class Request {
    private String id;
    private Course course;      // Курс, на который регистрируются
    private Users student;       // Студент, который подал заявку
    private String status;      // Статус: "PENDING", "APPROVED", "REJECTED"
    private LocalDateTime date; // Дата подачи

    public Request(String id, Course course, Users student) {
        this.id = id;
        this.course = course;
        this.student = student;
        this.status = "PENDING"; // По умолчанию статус "В ожидании"
        this.date = LocalDateTime.now();
    }

    // Геттеры и сеттеры
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Course getCourse() { return course; }
    public Users getStudent() { return student; }
}