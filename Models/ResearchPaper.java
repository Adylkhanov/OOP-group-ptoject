package Models;

import java.time.LocalDateTime;

class ResearchPaper {
    private String doi;
    private String title;
    private int pages;
    private LocalDateTime dateOfPublish;
    private String authors;

    public String getAuthors() {
        return authors;
    }
}