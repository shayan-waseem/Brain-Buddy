package com.brainbuddy.app.models;

public class StudySession {
    private int id;
    private String subject;
    private String topic;
    private String dateTime;
    private String mode;
    private String location;
    private int groupId;
    private int ownerId;

    public StudySession() {}
    public StudySession(int id, String subject, String topic, String dateTime,
                        String mode, String location, int groupId, int ownerId) {
        this.id = id; this.subject = subject; this.topic = topic;
        this.dateTime = dateTime; this.mode = mode; this.location = location;
        this.groupId = groupId; this.ownerId = ownerId;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
    public String getDateTime() { return dateTime; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }
    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public int getGroupId() { return groupId; }
    public void setGroupId(int groupId) { this.groupId = groupId; }
    public int getOwnerId() { return ownerId; }
    public void setOwnerId(int ownerId) { this.ownerId = ownerId; }
}
