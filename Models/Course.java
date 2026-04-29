package Models;

public class Course {

    private String code;
    private String name;
    private int credits;
    private CourseType type;
    private Teacher assignedTeacher;
    private LessonType assignedLesson;

    public Course(String code, String name, int credits, CourseType type) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.type = type;
    }

    void displayCourseInfo() {
        System.out.println("Course Code: " + code);
        System.out.println("Course Name: " + name);
        System.out.println("Credits: " + credits);
        System.out.println("Course Type: " + type);
    }

    void addInstructor(Teacher teacher, LessonType lessonType) {
        this.assignedTeacher = teacher;
        this.assignedLesson = lessonType;
    }
    
}
