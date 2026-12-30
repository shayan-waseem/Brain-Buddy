package com.brainbuddy.app.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.brainbuddy.app.models.Discussion;
import com.brainbuddy.app.models.ResourceItem;
import com.brainbuddy.app.models.StudyGroup;
import com.brainbuddy.app.models.StudySession;
import com.brainbuddy.app.models.Student;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BrainBuddyDatabase extends SQLiteOpenHelper {
    public static final String DB_NAME = "brain_buddy.db";
    private static final int DB_VERSION = 6;

    public BrainBuddyDatabase(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY, name TEXT, degree TEXT, semester INTEGER, subjects TEXT, interests TEXT, mode TEXT, availability TEXT, bio TEXT, university TEXT NOT NULL DEFAULT '')");
        db.execSQL("CREATE TABLE groups_table (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, subject TEXT, description TEXT, is_private INTEGER, max_members INTEGER, member_count INTEGER, owner_id INTEGER)");
        db.execSQL("CREATE TABLE memberships (group_id INTEGER, user_id INTEGER, status TEXT, PRIMARY KEY(group_id,user_id))");
        db.execSQL("CREATE TABLE sessions_table (id INTEGER PRIMARY KEY AUTOINCREMENT, subject TEXT, topic TEXT, date_time TEXT, mode TEXT, location TEXT, group_id INTEGER, owner_id INTEGER)");
        db.execSQL("CREATE TABLE resources (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, subject TEXT, type TEXT, description TEXT, uri TEXT, owner_id INTEGER, group_id INTEGER NOT NULL DEFAULT 0)");
        db.execSQL("CREATE TABLE discussions (id INTEGER PRIMARY KEY AUTOINCREMENT, subject TEXT, title TEXT, body TEXT, owner_id INTEGER, resolved INTEGER, group_id INTEGER NOT NULL DEFAULT 0)");
        db.execSQL("CREATE TABLE replies (id INTEGER PRIMARY KEY AUTOINCREMENT, discussion_id INTEGER, body TEXT, owner_id INTEGER)");
        db.execSQL("CREATE TABLE connections (from_id INTEGER, to_id INTEGER, status TEXT, PRIMARY KEY(from_id,to_id))");
        db.execSQL("CREATE TABLE notifications (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, message TEXT, is_read INTEGER)");
        db.execSQL("CREATE TABLE settings (key TEXT PRIMARY KEY, value TEXT)");
        db.execSQL("CREATE INDEX idx_memberships_user ON memberships(user_id)");
        db.execSQL("CREATE INDEX idx_replies_discussion ON replies(discussion_id)");
        db.execSQL("CREATE INDEX idx_notifications_unread ON notifications(is_read)");
        db.execSQL("CREATE INDEX idx_resources_group ON resources(group_id)");
        db.execSQL("CREATE INDEX idx_discussions_group ON discussions(group_id)");
        seed(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("CREATE INDEX IF NOT EXISTS idx_memberships_user ON memberships(user_id)");
            db.execSQL("CREATE INDEX IF NOT EXISTS idx_replies_discussion ON replies(discussion_id)");
            db.execSQL("CREATE INDEX IF NOT EXISTS idx_notifications_unread ON notifications(is_read)");
        }
        if (oldVersion < 3) {
            db.execSQL("ALTER TABLE resources ADD COLUMN group_id INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE discussions ADD COLUMN group_id INTEGER NOT NULL DEFAULT 0");
            db.execSQL("CREATE INDEX IF NOT EXISTS idx_resources_group ON resources(group_id)");
            db.execSQL("CREATE INDEX IF NOT EXISTS idx_discussions_group ON discussions(group_id)");
        }
        if (oldVersion < 4) {
            db.execSQL("INSERT OR IGNORE INTO memberships(group_id,user_id,status) " +
                    "SELECT id,owner_id,'joined' FROM groups_table WHERE owner_id > 0");
        }
        if (oldVersion < 5) {
            db.execSQL("UPDATE users SET name='Shayan' WHERE id=1 AND name='Shayan Ali'");
            seedAdditional(db);
        }
        if (oldVersion < 6) {
            db.execSQL("ALTER TABLE users ADD COLUMN university TEXT NOT NULL DEFAULT ''");
        }
    }

    private void seed(SQLiteDatabase db) {
        seedUser(db, 1, "Shayan", "BS Software Engineering", 6,
                "Data Structures and Algorithms,Database Systems,Software Construction",
                "Competitive programming,AI,UI/UX", "Both", "Weekdays after 4 PM",
                "Software engineering student who enjoys practical projects and collaborative learning.");
        seedUser(db, 2, "Areeba Khan", "BS Computer Science", 5,
                "Data Structures and Algorithms,Artificial Intelligence",
                "Machine learning,Debate", "Online", "Evenings",
                "Enjoys algorithms, ML and structured exam preparation.");
        seedUser(db, 3, "Hamza Raza", "BS Software Engineering", 6,
                "Database Systems,Software Engineering",
                "Databases,Testing,Startups", "In-person", "Saturday mornings",
                "Database and backend enthusiast.");
        seedUser(db, 4, "Zara Ahmed", "BS Computer Science", 4,
                "Object-Oriented Programming,Operating Systems",
                "Linux,Java,Technology", "Both", "Friday afternoons",
                "Java learner and open-source beginner.");

        insertGroup(db, "DSA Problem Solvers", "Data Structures and Algorithms",
                "Daily coding practice, topic explanations and interview preparation.", false, 12, 8, 2);
        insertGroup(db, "Database Exam Preparation", "Database Systems",
                "SQL joins, normalization and ER modeling revision for the midterm.", false, 10, 7, 3);
        insertGroup(db, "Java OOP Study Circle", "Object-Oriented Programming",
                "A private, focused circle for Java OOP lab and project support.", true, 8, 5, 1);
        insertGroup(db, "AI and ML Learners", "Artificial Intelligence",
                "Weekly discussions about machine learning fundamentals and Python projects.", false, 15, 9, 2);

        insertSession(db, "Database Systems", "SQL Joins", "Today, 4:00 PM", "Online",
                "meet.google.com/demo-database", 2, 3);
        insertSession(db, "Data Structures", "Graph Traversals", "Tomorrow, 11:00 AM", "In-person",
                "SSUET Library, Room 204", 1, 2);
        insertSession(db, "Software Construction", "JUnit Test Cases", "Friday, 2:30 PM", "Online",
                "Teams study room", 3, 1);

        insertDiscussion(db, "Data Structures and Algorithms", "How to approach the Dijkstra proof?",
                "I understand the algorithm but need help explaining the greedy correctness proof.", 2, false);
        insertDiscussion(db, "Database Systems", "Difference between 3NF and BCNF?",
                "Does every 3NF table satisfy BCNF? Please explain with an example.", 3, true);
        insertDiscussion(db, "Software Engineering", "How to structure use cases?",
                "Looking for a clean format for our group project use-case descriptions.", 1, false);

        db.execSQL("INSERT INTO replies(discussion_id,body,owner_id) VALUES(1,'Use the cut property and show that the discovered distance is minimal.',1)");
        db.execSQL("INSERT INTO replies(discussion_id,body,owner_id) VALUES(2,'BCNF is stricter. A 3NF relation can still fail BCNF in some overlapping-candidate-key cases.',1)");

        db.execSQL("INSERT INTO notifications(title,message,is_read) VALUES('Join request','Areeba requested to join Java OOP Study Circle',0)");
        db.execSQL("INSERT INTO notifications(title,message,is_read) VALUES('Session reminder','Database Systems — SQL Joins starts today at 4:00 PM',0)");
        db.execSQL("INSERT INTO notifications(title,message,is_read) VALUES('New reply','Hamza replied to your database discussion',1)");
        seedAdditional(db);
    }

    private void seedAdditional(SQLiteDatabase db) {
        seedUser(db, 5, "Mariam Siddiqui", "BS Software Engineering", 5,
                "Software Construction,Object-Oriented Programming",
                "Testing,Design Patterns", "Both", "Weekday evenings",
                "Interested in maintainable software and collaborative code reviews.");
        seedUser(db, 6, "Usman Farooq", "BS Computer Science", 6,
                "Artificial Intelligence,Data Structures and Algorithms",
                "Search,Robotics,Algorithms", "Online", "Weekend afternoons",
                "Enjoys solving algorithm and artificial intelligence problems.");

        int operatingSystemsGroup = insertGroup(db, "Operating Systems Lab Crew", "Operating Systems",
                "Review processes, memory, concurrency and file systems together.", false, 10, 6, 4);
        int constructionGroup = insertGroup(db, "Software Construction Workshop", "Software Construction",
                "Practice testing, design, code review and maintainable Java.", false, 8, 4, 5);

        insertSession(db, "Operating Systems", "Process Scheduling Review", "Saturday, 1:00 PM",
                "Online", "Study room link", operatingSystemsGroup, 4);
        insertSession(db, "Artificial Intelligence", "Search Algorithms", "Sunday, 11:00 AM",
                "In-person", "Library, Room 108", 4, 6);
        insertSession(db, "Object-Oriented Programming", "Java Design Patterns", "Monday, 3:00 PM",
                "Online", "Teams study room", constructionGroup, 5);

        insertResource(db, "OpenDSA: Data Structures and Algorithms", "Data Structures and Algorithms",
                "Open textbook", "Virginia Tech interactive modules for data structures and algorithms.",
                "https://opendsa-server.cs.vt.edu/ODSA/Books/CS3/html/", 2);
        insertResource(db, "Database Systems (MIT 6.830)", "Database Systems", "Course notes",
                "MIT OpenCourseWare lectures and assignments on database systems.",
                "https://ocw.mit.edu/courses/6-830-database-systems-fall-2010/", 3);
        insertResource(db, "Operating Systems: Three Easy Pieces", "Operating Systems",
                "Free online textbook", "University of Wisconsin–Madison text on virtualization, concurrency and persistence.",
                "https://pages.cs.wisc.edu/~remzi/OSTEP/", 4);
        insertResource(db, "Software Construction (MIT 6.005)", "Software Construction",
                "Course notes", "MIT OpenCourseWare materials on testing, specifications, design and concurrency.",
                "https://ocw.mit.edu/courses/6-005-software-construction-spring-2016/", 5);
        insertResource(db, "Introduction to Artificial Intelligence (Berkeley CS 188)",
                "Artificial Intelligence", "Open textbook",
                "UC Berkeley course text on search, reasoning, decision-making and learning.",
                "https://inst.eecs.berkeley.edu/~cs188/textbook/", 6);
        insertResource(db, "Java Object-Oriented Programming Tutorials", "Object-Oriented Programming",
                "Official tutorials", "Official Java learning materials for classes, objects and core language concepts.",
                "https://dev.java/learn/language/oop/", 1);
        insertResource(db, "Introduction to Algorithms (MIT 6.006)", "Data Structures and Algorithms",
                "Course notes", "MIT OpenCourseWare lectures, assignments and notes on algorithms.",
                "https://ocw.mit.edu/courses/6-006-introduction-to-algorithms-fall-2011/", 2);

        insertDiscussion(db, "Operating Systems", "What is a race condition in a shared counter?",
                "I can reproduce inconsistent values with two threads. What synchronization concept should I review?",
                5, false);
        insertDiscussion(db, "Object-Oriented Programming", "When should I use an interface in Java?",
                "I understand implementing interfaces, but how do I decide when one improves the design?",
                6, false);
        insertDiscussion(db, "Data Structures and Algorithms", "How does BFS find a shortest path?",
                "Could someone explain why breadth-first search gives shortest paths in an unweighted graph?",
                4, false);
    }

    private void seedUser(SQLiteDatabase db, int id, String name, String degree, int semester,
                          String subjects, String interests, String mode, String availability, String bio) {
        ContentValues v = new ContentValues();
        v.put("id", id); v.put("name", name); v.put("degree", degree); v.put("semester", semester);
        v.put("subjects", subjects); v.put("interests", interests); v.put("mode", mode);
        v.put("availability", availability); v.put("bio", bio);
        db.insert("users", null, v);
    }

    private int insertGroup(SQLiteDatabase db, String name, String subject, String description,
                            boolean isPrivate, int max, int count, int owner) {
        ContentValues v = new ContentValues();
        v.put("name", name); v.put("subject", subject); v.put("description", description);
        v.put("is_private", isPrivate ? 1 : 0); v.put("max_members", max);
        v.put("member_count", count); v.put("owner_id", owner);
        long groupId = db.insert("groups_table", null, v);
        if (groupId > 0) {
            ContentValues membership = new ContentValues();
            membership.put("group_id", groupId);
            membership.put("user_id", owner);
            membership.put("status", "joined");
            db.insertOrThrow("memberships", null, membership);
        }
        return (int) groupId;
    }

    private void insertSession(SQLiteDatabase db, String subject, String topic, String date,
                               String mode, String location, int groupId, int ownerId) {
        ContentValues v = new ContentValues();
        v.put("subject", subject); v.put("topic", topic); v.put("date_time", date);
        v.put("mode", mode); v.put("location", location); v.put("group_id", groupId); v.put("owner_id", ownerId);
        db.insert("sessions_table", null, v);
    }

    private void insertResource(SQLiteDatabase db, String title, String subject, String type,
                                String description, String uri, int owner) {
        ContentValues v = new ContentValues();
        v.put("title", title); v.put("subject", subject); v.put("type", type);
        v.put("description", description); v.put("uri", uri); v.put("owner_id", owner);
        db.insert("resources", null, v);
    }

    private void insertDiscussion(SQLiteDatabase db, String subject, String title, String body,
                                  int owner, boolean resolved) {
        ContentValues v = new ContentValues();
        v.put("subject", subject); v.put("title", title); v.put("body", body);
        v.put("owner_id", owner); v.put("resolved", resolved ? 1 : 0);
        db.insert("discussions", null, v);
    }

    public Student getStudent(int id) {
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor c = db.rawQuery("SELECT * FROM users WHERE id=?", new String[]{String.valueOf(id)})) {
            if (c.moveToFirst()) {
                return new Student(c.getInt(0), c.getString(1), c.getString(2), c.getInt(3),
                        split(c.getString(4)), split(c.getString(5)), c.getString(6), c.getString(7),
                        c.getString(8), c.getString(9));
            }
        }
        return null;
    }

    public int updateStudentName(int id, String name) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        return getWritableDatabase().update("users", values, "id=?", new String[]{String.valueOf(id)});
    }

    private void addNotification(SQLiteDatabase db, String title, String message) {
        ContentValues notification = new ContentValues();
        notification.put("title", title);
        notification.put("message", message);
        notification.put("is_read", 0);
        db.insertOrThrow("notifications", null, notification);
    }

    public int updateStudentProfile(int id, String name, String degree, String subjects,
                                    String mode, String availability) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("degree", degree);
        values.put("subjects", subjects);
        values.put("mode", mode);
        values.put("availability", availability);
        return getWritableDatabase().update("users", values, "id=?", new String[]{String.valueOf(id)});
    }

    public int updateStudentProfile(int id, String name, String degree, int semester,
                                    String subjects, String interests, String mode,
                                    String availability, String bio) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("degree", degree);
        values.put("semester", semester);
        values.put("subjects", subjects);
        values.put("interests", interests);
        values.put("mode", mode);
        values.put("availability", availability);
        values.put("bio", bio);
        return getWritableDatabase().update("users", values, "id=?", new String[]{String.valueOf(id)});
    }

    public int updateStudentProfile(int id, String name, String university, String degree,
                                    int semester, String subjects, String interests, String mode,
                                    String availability, String bio) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("university", university);
        values.put("degree", degree);
        values.put("semester", semester);
        values.put("subjects", subjects);
        values.put("interests", interests);
        values.put("mode", mode);
        values.put("availability", availability);
        values.put("bio", bio);
        return getWritableDatabase().update("users", values, "id=?", new String[]{String.valueOf(id)});
    }

    public List<StudyGroup> getGroups() {
        List<StudyGroup> out = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT id,name,subject,description,is_private,max_members,member_count,owner_id FROM groups_table ORDER BY id", null)) {
            while (c.moveToNext()) out.add(new StudyGroup(c.getInt(0), c.getString(1), c.getString(2),
                    c.getString(3), c.getInt(4) == 1, c.getInt(5), c.getInt(6), c.getInt(7)));
        }
        return out;
    }

    public long insertGroup(StudyGroup g) {
        ContentValues v = new ContentValues();
        v.put("name", g.getName()); v.put("subject", g.getSubject()); v.put("description", g.getDescription());
        v.put("is_private", g.isPrivate() ? 1 : 0); v.put("max_members", g.getMaxMembers());
        v.put("member_count", 1); v.put("owner_id", g.getOwnerId());
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            long id = db.insert("groups_table", null, v);
            if (id > 0) {
                ContentValues membership = new ContentValues();
                membership.put("group_id", id);
                membership.put("user_id", g.getOwnerId());
                membership.put("status", "joined");
                db.insertOrThrow("memberships", null, membership);
                addNotification(db, "Study group created", g.getName() + " is ready for students.");
                db.setTransactionSuccessful();
            }
            return id;
        } finally {
            db.endTransaction();
        }
    }

    public long joinGroup(int groupId, int userId) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            String groupName;
            int memberCount;
            int maxMembers;
            boolean isPrivate;
            try (Cursor cursor = db.rawQuery(
                    "SELECT name,member_count,max_members,is_private FROM groups_table WHERE id=?",
                    new String[]{String.valueOf(groupId)})) {
                if (!cursor.moveToFirst()) return -2;
                groupName = cursor.getString(0);
                memberCount = cursor.getInt(1);
                maxMembers = cursor.getInt(2);
                isPrivate = cursor.getInt(3) == 1;
            }
            if (memberCount >= maxMembers) return -2;
            ContentValues values = new ContentValues();
            values.put("group_id", groupId);
            values.put("user_id", userId);
            values.put("status", isPrivate ? "pending" : "joined");
            long result = db.insertWithOnConflict(
                    "memberships", null, values, SQLiteDatabase.CONFLICT_IGNORE);
            if (result != -1) {
                if (!isPrivate) {
                    db.execSQL("UPDATE groups_table SET member_count=member_count+1 WHERE id=?",
                            new Object[]{groupId});
                }
                addNotification(db, isPrivate ? "Join request sent" : "Group joined",
                        isPrivate ? "Your request to join " + groupName + " is pending."
                                : "You joined " + groupName + ".");
                db.setTransactionSuccessful();
            }
            return result;
        } finally {
            db.endTransaction();
        }
    }

    public String getMembershipStatus(int groupId, int userId) {
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT status FROM memberships WHERE group_id=? AND user_id=?",
                new String[]{String.valueOf(groupId), String.valueOf(userId)})) {
            return c.moveToFirst() ? c.getString(0) : null;
        }
    }

    public long requestConnection(int fromUserId, int toUserId, String name) {
        if (fromUserId <= 0 || toUserId <= 0 || fromUserId == toUserId) return -1;
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            ContentValues connection = new ContentValues();
            connection.put("from_id", fromUserId);
            connection.put("to_id", toUserId);
            connection.put("status", "pending");
            long result = db.insertWithOnConflict(
                    "connections", null, connection, SQLiteDatabase.CONFLICT_IGNORE);
            if (result != -1) {
                addNotification(db, "Connection request sent",
                        "Your study partner request to " + name + " is pending.");
                db.setTransactionSuccessful();
            }
            return result;
        } finally {
            db.endTransaction();
        }
    }

    public List<Integer> getConnectionRequests(int fromUserId) {
        List<Integer> requested = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT to_id FROM connections WHERE from_id=? AND status='pending'",
                new String[]{String.valueOf(fromUserId)})) {
            while (c.moveToNext()) requested.add(c.getInt(0));
        }
        return requested;
    }

    public List<StudySession> getSessions() {
        List<StudySession> out = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT id,subject,topic,date_time,mode,location,group_id,owner_id FROM sessions_table ORDER BY id", null)) {
            while (c.moveToNext()) out.add(new StudySession(c.getInt(0), c.getString(1), c.getString(2),
                    c.getString(3), c.getString(4), c.getString(5), c.getInt(6), c.getInt(7)));
        }
        return out;
    }

    public long insertSession(StudySession s) {
        ContentValues v = new ContentValues();
        v.put("subject", s.getSubject()); v.put("topic", s.getTopic()); v.put("date_time", s.getDateTime());
        v.put("mode", s.getMode()); v.put("location", s.getLocation());
        v.put("group_id", s.getGroupId()); v.put("owner_id", s.getOwnerId());
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            long id = db.insert("sessions_table", null, v);
            if (id > 0) {
                addNotification(db, "Study session scheduled",
                        s.getTopic() + " • " + s.getDateTime());
                db.setTransactionSuccessful();
            }
            return id;
        } finally {
            db.endTransaction();
        }
    }

    public List<ResourceItem> getResources() {
        return getResources(0);
    }

    public List<ResourceItem> getResources(int groupId) {
        List<ResourceItem> out = new ArrayList<>();
        String query = "SELECT id,title,subject,type,description,uri,owner_id,group_id FROM resources ";
        String[] args = null;
        if (groupId > 0) {
            query += "WHERE group_id=? ";
            args = new String[]{String.valueOf(groupId)};
        }
        query += "ORDER BY id DESC";
        try (Cursor c = getReadableDatabase().rawQuery(query, args)) {
            while (c.moveToNext()) {
                ResourceItem item = new ResourceItem(c.getInt(0), c.getString(1), c.getString(2),
                        c.getString(3), c.getString(4), c.getString(5), c.getInt(6));
                item.setGroupId(c.getInt(7));
                out.add(item);
            }
        }
        return out;
    }

    public long insertResource(ResourceItem r) {
        ContentValues v = new ContentValues();
        v.put("title", r.getTitle()); v.put("subject", r.getSubject()); v.put("type", r.getType());
        v.put("description", r.getDescription()); v.put("uri", r.getUri()); v.put("owner_id", r.getOwnerId());
        v.put("group_id", r.getGroupId());
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            long id = db.insert("resources", null, v);
            if (id > 0) {
                addNotification(db, "Resource saved", r.getTitle() + " was added to your library.");
                db.setTransactionSuccessful();
            }
            return id;
        } finally {
            db.endTransaction();
        }
    }

    public List<Discussion> getDiscussions() {
        return getDiscussions(0);
    }

    public List<Discussion> getDiscussions(int groupId) {
        List<Discussion> out = new ArrayList<>();
        String query = "SELECT d.id,d.subject,d.title,d.body,d.owner_id,d.resolved,COUNT(r.id),d.group_id " +
                "FROM discussions d LEFT JOIN replies r ON r.discussion_id=d.id ";
        String[] args = null;
        if (groupId > 0) {
            query += "WHERE d.group_id=? ";
            args = new String[]{String.valueOf(groupId)};
        }
        query += "GROUP BY d.id ORDER BY d.id DESC";
        try (Cursor c = getReadableDatabase().rawQuery(query, args)) {
            while (c.moveToNext()) {
                Discussion discussion = new Discussion(c.getInt(0), c.getString(1), c.getString(2),
                        c.getString(3), c.getInt(4), c.getInt(5) == 1, c.getInt(6));
                discussion.setGroupId(c.getInt(7));
                out.add(discussion);
            }
        }
        return out;
    }

    public Discussion getDiscussion(int discussionId) {
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT d.id,d.subject,d.title,d.body,d.owner_id,d.resolved,COUNT(r.id),d.group_id " +
                        "FROM discussions d LEFT JOIN replies r ON r.discussion_id=d.id " +
                        "WHERE d.id=? GROUP BY d.id",
                new String[]{String.valueOf(discussionId)})) {
            if (c.moveToFirst()) {
                Discussion discussion = new Discussion(c.getInt(0), c.getString(1), c.getString(2),
                        c.getString(3), c.getInt(4), c.getInt(5) == 1, c.getInt(6));
                discussion.setGroupId(c.getInt(7));
                return discussion;
            }
        }
        return null;
    }

    public List<String> getReplies(int discussionId) {
        List<String> replies = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT body FROM replies WHERE discussion_id=? ORDER BY id",
                new String[]{String.valueOf(discussionId)})) {
            while (c.moveToNext()) replies.add(c.getString(0));
        }
        return replies;
    }

    public long insertReply(int discussionId, int ownerId, String body) {
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            ContentValues reply = new ContentValues();
            reply.put("discussion_id", discussionId);
            reply.put("owner_id", ownerId);
            reply.put("body", body);
            long result = db.insert("replies", null, reply);
            if (result != -1) {
                addNotification(db, "Reply posted", "Your reply was added to the discussion.");
                db.setTransactionSuccessful();
            }
            return result;
        } finally {
            db.endTransaction();
        }
    }

    public int setDiscussionResolved(int discussionId, boolean resolved) {
        ContentValues values = new ContentValues();
        values.put("resolved", resolved ? 1 : 0);
        return getWritableDatabase().update(
                "discussions", values, "id=?", new String[]{String.valueOf(discussionId)});
    }

    public long insertDiscussion(Discussion d) {
        ContentValues v = new ContentValues();
        v.put("subject", d.getSubject()); v.put("title", d.getTitle()); v.put("body", d.getBody());
        v.put("owner_id", d.getOwnerId()); v.put("resolved", d.isResolved() ? 1 : 0);
        v.put("group_id", d.getGroupId());
        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            long id = db.insert("discussions", null, v);
            if (id > 0) {
                addNotification(db, "Discussion posted", d.getTitle() + " is ready for replies.");
                db.setTransactionSuccessful();
            }
            return id;
        } finally {
            db.endTransaction();
        }
    }

    private static List<String> split(String value) {
        if (value == null || value.trim().isEmpty()) return new ArrayList<>();
        return Arrays.asList(value.split("\\s*,\\s*"));
    }

    public int getNotificationCount() {
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT COUNT(*) FROM notifications WHERE is_read=0", null)) {
            return c.moveToFirst() ? c.getInt(0) : 0;
        }
    }

    public List<String> getNotifications() {
        List<String> notifications = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT title,message,is_read FROM notifications ORDER BY id DESC", null)) {
            while (c.moveToNext()) {
                notifications.add(c.getString(0) + "\n" + c.getString(1)
                        + (c.getInt(2) == 0 ? "\nUnread" : "\nRead"));
            }
        }
        return notifications;
    }

    public void markNotificationsRead() {
        getWritableDatabase().execSQL("UPDATE notifications SET is_read=1");
    }
}
