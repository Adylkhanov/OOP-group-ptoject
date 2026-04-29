package Models;

import java.time.LocalDateTime;

public class Complaint {
    private String id;
    private String text;
    private UrgancyLevel urgency;
    private LocalDateTime createdAt;
}