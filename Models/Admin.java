package Models;

import java.util.List;

public class Admin extends Employee {

    public void addUser(Users user) {}

    public void deleteUser(Users user) {}

    public void update(Users user) {}

    public void promote(Users user, TeachPositions position) {}

    public List<Logs> viewLogs() {
        return null;
    }
}