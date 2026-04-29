package Models;

public class Grade {
    private double firstAtt;
    private double secondAtt;
    private double finalExam;

  
    public Grade(double firstAtt, double secondAtt, double finalExam) {
        this.firstAtt = firstAtt;
        this.secondAtt = secondAtt;
        this.finalExam = finalExam;
    }

    public double total() {
        return firstAtt + secondAtt + finalExam;
    }

    public String GradeLetter() {
        double t = total();
        if (t >= 95) return "A";
        if (t >= 90) return "A-";
        if (t >= 85) return "B+";
        if (t >= 80) return "B";
        return "F";
    }
}