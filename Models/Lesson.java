package Models;

import java.time.LocalDateTime;

public class Lesson {

    private int id;
    private LessonType type; 
    private String room;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Course course;
    private Teacher teacher;

   
    public Lesson(int id, LessonType type, String room, LocalDateTime startTime, LocalDateTime endTime, Course course, Teacher teacher) {
        this.id = id;
        this.type = type;
        this.room = room;
        this.startTime = startTime;
        this.endTime = endTime;
        this.course = course;
        this.teacher = teacher;
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LessonType getType() { return type; }
    public void setType(LessonType type) { this.type = type; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
}