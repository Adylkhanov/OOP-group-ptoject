package Models;

import java.util.List;

public abstract class Users {
    private String id;
    private String password;
    private String firstName;
    private String lastName;
    private Language language;


    public void authorization() {}

    public void logout() {}

    public void registration() {}

    public void switchLang(Language lang) {}
}