package Models;

import java.time.LocalDateTime;

public class TechRequest {
    private String id;
    private String title;
    private String description;
    private RequestStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime viewedAt;

    public void markViewd() {}
}