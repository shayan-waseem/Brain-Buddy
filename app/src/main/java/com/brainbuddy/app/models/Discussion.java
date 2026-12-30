package com.brainbuddy.app.models;

public class Discussion {
    private int id;
    private String subject;
    private String title;
    private String body;
    private int ownerId;
    private boolean resolved;
    private int replyCount;
    private int groupId;

    public Discussion() {}
    public Discussion(int id, String subject, String title, String body,
                      int ownerId, boolean resolved, int replyCount) {
        this.id = id; this.subject = subject; this.title = title; this.body = body;
        this.ownerId = ownerId; this.resolved = resolved; this.replyCount = replyCount;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }
    public int getOwnerId() { return ownerId; }
    public void setOwnerId(int ownerId) { this.ownerId = ownerId; }
    public boolean isResolved() { return resolved; }
    public void setResolved(boolean resolved) { this.resolved = resolved; }
    public int getReplyCount() { return replyCount; }
    public void setReplyCount(int replyCount) { this.replyCount = replyCount; }
    public int getGroupId() { return groupId; }
    public void setGroupId(int groupId) { this.groupId = groupId; }
}
