package Models;


import java.time.LocalDateTime;


public class Message {


    private String id;
    private String text;
    private LocalDateTime sentDate;

    
    private String senderId;
    private String recieveID; 


    public Message(String id, String senderId, String recieveID, String text) {
        this.id = id;
        this.senderId = senderId;
        this.recieveID = recieveID;
        this.text = text;
        this.sentDate = LocalDateTime.now(); 
    }


    public String getId() {
        return id;
    }

    public String getSenderId() {
        return senderId;
    }

    public String getRecieveID() {
        return recieveID;
    }

    public String getText() {
        return text;
    }

    public LocalDateTime getSentDate() {
        return sentDate;
    }

    @Override
    public String toString() {
        return "Message from " + senderId + " to " + recieveID + ": " + text;
    }
}