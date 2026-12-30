package com.brainbuddy.app.repositories;

import android.content.Context;

import com.brainbuddy.app.database.BrainBuddyDatabase;
import com.brainbuddy.app.models.Discussion;
import com.brainbuddy.app.models.ResourceItem;
import com.brainbuddy.app.models.StudyGroup;
import com.brainbuddy.app.models.StudySession;
import com.brainbuddy.app.models.Student;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BrainBuddyRepository {
    private static final ExecutorService DATABASE_EXECUTOR = Executors.newSingleThreadExecutor();
    private final BrainBuddyDatabase database;

    public BrainBuddyRepository(Context context) {
        database = new BrainBuddyDatabase(context.getApplicationContext());
    }

    public void execute(Runnable work) { DATABASE_EXECUTOR.execute(work); }
    public Student getStudent(int id) { return database.getStudent(id); }
    public int updateStudentName(int id, String name) { return database.updateStudentName(id, name); }
    public int updateStudentProfile(int id, String name, String degree, String subjects,
                                    String mode, String availability) {
        return database.updateStudentProfile(id, name, degree, subjects, mode, availability);
    }
    public int updateStudentProfile(int id, String name, String degree, int semester,
                                    String subjects, String interests, String mode,
                                    String availability, String bio) {
        return database.updateStudentProfile(
                id, name, degree, semester, subjects, interests, mode, availability, bio);
    }
    public int updateStudentProfile(int id, String name, String university, String degree,
                                    int semester, String subjects, String interests, String mode,
                                    String availability, String bio) {
        return database.updateStudentProfile(id, name, university, degree, semester,
                subjects, interests, mode, availability, bio);
    }
    public List<StudyGroup> getGroups() { return database.getGroups(); }
    public long insertGroup(StudyGroup group) { return database.insertGroup(group); }
    public long joinGroup(int groupId, int userId) { return database.joinGroup(groupId, userId); }
    public String getMembershipStatus(int groupId, int userId) {
        return database.getMembershipStatus(groupId, userId);
    }
    public long requestConnection(int fromUserId, int toUserId, String name) {
        return database.requestConnection(fromUserId, toUserId, name);
    }
    public List<Integer> getConnectionRequests(int fromUserId) {
        return database.getConnectionRequests(fromUserId);
    }
    public List<StudySession> getSessions() { return database.getSessions(); }
    public long insertSession(StudySession session) { return database.insertSession(session); }
    public List<ResourceItem> getResources() { return database.getResources(); }
    public List<ResourceItem> getResources(int groupId) { return database.getResources(groupId); }
    public long insertResource(ResourceItem resource) { return database.insertResource(resource); }
    public List<Discussion> getDiscussions() { return database.getDiscussions(); }
    public List<Discussion> getDiscussions(int groupId) { return database.getDiscussions(groupId); }
    public Discussion getDiscussion(int discussionId) { return database.getDiscussion(discussionId); }
    public long insertDiscussion(Discussion discussion) { return database.insertDiscussion(discussion); }
    public List<String> getReplies(int discussionId) { return database.getReplies(discussionId); }
    public long insertReply(int discussionId, int ownerId, String body) {
        return database.insertReply(discussionId, ownerId, body);
    }
    public int setDiscussionResolved(int discussionId, boolean resolved) {
        return database.setDiscussionResolved(discussionId, resolved);
    }
    public int getNotificationCount() { return database.getNotificationCount(); }
    public java.util.List<String> getNotifications() { return database.getNotifications(); }
    public void markNotificationsRead() { database.markNotificationsRead(); }
}
