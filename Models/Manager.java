package Models;

public class Manager extends Employee {
    private ManagerType type;

    public void assignCourse(Teacher teacher, Course course) {}

    public void approveRegister(Request request) {}

    public void manageName(String name) {}

    public AcadReport createReport() {
        return null;
    } 	

    public NewsTable createNewsTable() {
        return null;
    }

    public News createNews() {
        return null;
    }
}