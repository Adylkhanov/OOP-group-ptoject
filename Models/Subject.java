package Models;

interface Subject {
    void attach(Observer observer);

    void detach(Observer observer);

    void notification(ResearchPaper paper);
}