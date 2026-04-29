package Models;
import java.util.List;

public class Student extends Users {
    private double gpa;
    private int yearOfStudy;
    private int credits;
    private String speciality;
    private Faculty faculty;
    private List<Course> courses;
    private GraduateType gradeOfEdu;

    public RegistrationRequest registerCourse(Course course) {
        return null;
    }

    public TeacherScore rateTeachers(Teacher teacher, int rate) {
        return null;
    }

    public Transcript getTranscripts() {
        return null;
    }

    public void viewInfoAboutCourse(Course course) {}

    public void markAttendance() {}

    public List<Course> viewCourse() {
        return null;
    }
}	