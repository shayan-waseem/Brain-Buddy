package com.brainbuddy.app.models;

public class ResourceItem {
    private int id;
    private String title;
    private String subject;
    private String type;
    private String description;
    private String uri;
    private int ownerId;
    private int groupId;

    public ResourceItem() {}
    public ResourceItem(int id, String title, String subject, String type,
                        String description, String uri, int ownerId) {
        this.id = id; this.title = title; this.subject = subject;
        this.type = type; this.description = description; this.uri = uri; this.ownerId = ownerId;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getUri() { return uri; }
    public void setUri(String uri) { this.uri = uri; }
    public int getOwnerId() { return ownerId; }
    public void setOwnerId(int ownerId) { this.ownerId = ownerId; }
    public int getGroupId() { return groupId; }
    public void setGroupId(int groupId) { this.groupId = groupId; }
}
