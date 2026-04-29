package Models;


import java.util.Comparator;

interface Researcher {
    void printPapers(Comparator<ResearchPaper> c);

    int getIndex();

    void publishPapers();

    void joinResearch();

    void deleteResearch();
}