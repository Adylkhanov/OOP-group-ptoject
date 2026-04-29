package Models;


import java.time.LocalDateTime;


public class RegistrationRequest {


    private Course courseToReg;             
    private RegistrationStatus status;      
    private LocalDateTime dateCreate;      


    public RegistrationRequest(Course courseToReg, RegistrationStatus status) {
        this.courseToReg = courseToReg;
        this.status = status;
   
        this.dateCreate = LocalDateTime.now();
    }

    public Course getCourseToReg() {
        return courseToReg;
    }

    public void setCourseToReg(Course courseToReg) {
        this.courseToReg = courseToReg;
    }

    public RegistrationStatus getStatus() {
        return status;
    }

    public void setStatus(RegistrationStatus status) {
        this.status = status;
    }

    public LocalDateTime getDateCreate() {
        return dateCreate;
    }

    public void setDateCreate(LocalDateTime dateCreate) {
        this.dateCreate = dateCreate;
    }
}