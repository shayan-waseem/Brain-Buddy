package com.brainbuddy.app.models;

public class StudyGroup {
    private int id;
    private String name;
    private String subject;
    private String description;
    private boolean isPrivate;
    private int maxMembers;
    private int memberCount;
    private int ownerId;

    public StudyGroup() {}
    public StudyGroup(int id, String name, String subject, String description,
                      boolean isPrivate, int maxMembers, int memberCount, int ownerId) {
        this.id = id; this.name = name; this.subject = subject;
        this.description = description; this.isPrivate = isPrivate;
        this.maxMembers = maxMembers; this.memberCount = memberCount; this.ownerId = ownerId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isPrivate() { return isPrivate; }
    public void setPrivate(boolean isPrivate) { this.isPrivate = isPrivate; }
    public int getMaxMembers() { return maxMembers; }
    public void setMaxMembers(int maxMembers) { this.maxMembers = maxMembers; }
    public int getMemberCount() { return memberCount; }
    public void setMemberCount(int memberCount) { this.memberCount = memberCount; }
    public int getOwnerId() { return ownerId; }
    public void setOwnerId(int ownerId) { this.ownerId = ownerId; }
}
