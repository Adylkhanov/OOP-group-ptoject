package Models;

import java.util.List;
import java.util.ArrayList;


public class Transcript {

   
    private List<Grade> marks;

    
    public Transcript() {
       
        this.marks = new ArrayList<>();
    }


    public double calculateGPA() {
        if (marks == null || marks.isEmpty()) {
            return 0.0;
        }

        double totalSum = 0;
        for (Grade grade : marks) {
         
            totalSum += grade.total();
        }

        return totalSum / marks.size();
    }


    public List<Grade> getMarks() {
        return marks;
    }

    public void setMarks(List<Grade> marks) {
        this.marks = marks;
    }
  
    public void addGrade(Grade grade) {
        this.marks.add(grade);
    }
}