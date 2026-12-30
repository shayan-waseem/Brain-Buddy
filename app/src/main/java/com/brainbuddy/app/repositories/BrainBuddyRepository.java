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
    private final BrainBuddyDatabase database;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public BrainBuddyRepository(Context context) {
        database = new BrainBuddyDatabase(context.getApplicationContext());
    }

    public void execute(Runnable work) { executor.execute(work); }
    public Student getStudent(int id) { return database.getStudent(id); }
    public List<StudyGroup> getGroups() { return database.getGroups(); }
    public long insertGroup(StudyGroup group) { return database.insertGroup(group); }
    public long joinGroup(int groupId, int userId) { return database.joinGroup(groupId, userId); }
    public List<StudySession> getSessions() { return database.getSessions(); }
    public long insertSession(StudySession session) { return database.insertSession(session); }
    public List<ResourceItem> getResources() { return database.getResources(); }
    public long insertResource(ResourceItem resource) { return database.insertResource(resource); }
    public List<Discussion> getDiscussions() { return database.getDiscussions(); }
    public long insertDiscussion(Discussion discussion) { return database.insertDiscussion(discussion); }
    public int getNotificationCount() { return database.getNotificationCount(); }
    public java.util.List<String> getNotifications() { return database.getNotifications(); }
    public void markNotificationsRead() { database.markNotificationsRead(); }
}
