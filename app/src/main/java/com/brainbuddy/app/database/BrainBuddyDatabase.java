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
    private static final int DB_VERSION = 1;

    public BrainBuddyDatabase(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY, name TEXT, degree TEXT, semester INTEGER, subjects TEXT, interests TEXT, mode TEXT, availability TEXT, bio TEXT)");
        db.execSQL("CREATE TABLE groups_table (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, subject TEXT, description TEXT, is_private INTEGER, max_members INTEGER, member_count INTEGER, owner_id INTEGER)");
        db.execSQL("CREATE TABLE memberships (group_id INTEGER, user_id INTEGER, status TEXT, PRIMARY KEY(group_id,user_id))");
        db.execSQL("CREATE TABLE sessions_table (id INTEGER PRIMARY KEY AUTOINCREMENT, subject TEXT, topic TEXT, date_time TEXT, mode TEXT, location TEXT, group_id INTEGER, owner_id INTEGER)");
        db.execSQL("CREATE TABLE resources (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, subject TEXT, type TEXT, description TEXT, uri TEXT, owner_id INTEGER)");
        db.execSQL("CREATE TABLE discussions (id INTEGER PRIMARY KEY AUTOINCREMENT, subject TEXT, title TEXT, body TEXT, owner_id INTEGER, resolved INTEGER)");
        db.execSQL("CREATE TABLE replies (id INTEGER PRIMARY KEY AUTOINCREMENT, discussion_id INTEGER, body TEXT, owner_id INTEGER)");
        db.execSQL("CREATE TABLE connections (from_id INTEGER, to_id INTEGER, status TEXT, PRIMARY KEY(from_id,to_id))");
        db.execSQL("CREATE TABLE notifications (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, message TEXT, is_read INTEGER)");
        db.execSQL("CREATE TABLE settings (key TEXT PRIMARY KEY, value TEXT)");
        seed(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS groups_table");
        db.execSQL("DROP TABLE IF EXISTS memberships");
        db.execSQL("DROP TABLE IF EXISTS sessions_table");
        db.execSQL("DROP TABLE IF EXISTS resources");
        db.execSQL("DROP TABLE IF EXISTS discussions");
        db.execSQL("DROP TABLE IF EXISTS replies");
        db.execSQL("DROP TABLE IF EXISTS connections");
        db.execSQL("DROP TABLE IF EXISTS notifications");
        db.execSQL("DROP TABLE IF EXISTS settings");
        onCreate(db);
    }

    private void seed(SQLiteDatabase db) {
        seedUser(db, 1, "Shayan Ali", "BS Software Engineering", 6,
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

        insertResource(db, "SQL Joins Cheat Sheet", "Database Systems", "PDF",
                "Quick reference for INNER, LEFT, RIGHT and FULL joins.", "", 3);
        insertResource(db, "Graphs - Lecture Notes", "Data Structures and Algorithms", "Document",
                "DFS, BFS and shortest-path summaries.", "", 2);
        insertResource(db, "Java OOP Patterns", "Object-Oriented Programming", "Slides",
                "Inheritance, composition and polymorphism examples.", "", 1);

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
    }

    private void seedUser(SQLiteDatabase db, int id, String name, String degree, int semester,
                          String subjects, String interests, String mode, String availability, String bio) {
        ContentValues v = new ContentValues();
        v.put("id", id); v.put("name", name); v.put("degree", degree); v.put("semester", semester);
        v.put("subjects", subjects); v.put("interests", interests); v.put("mode", mode);
        v.put("availability", availability); v.put("bio", bio);
        db.insert("users", null, v);
    }

    private void insertGroup(SQLiteDatabase db, String name, String subject, String description,
                             boolean isPrivate, int max, int count, int owner) {
        ContentValues v = new ContentValues();
        v.put("name", name); v.put("subject", subject); v.put("description", description);
        v.put("is_private", isPrivate ? 1 : 0); v.put("max_members", max);
        v.put("member_count", count); v.put("owner_id", owner);
        db.insert("groups_table", null, v);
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
                        split(c.getString(4)), split(c.getString(5)), c.getString(6), c.getString(7), c.getString(8));
            }
        }
        return null;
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
        return getWritableDatabase().insert("groups_table", null, v);
    }

    public long joinGroup(int groupId, int userId) {
        ContentValues v = new ContentValues();
        v.put("group_id", groupId); v.put("user_id", userId); v.put("status", "pending");
        long result = getWritableDatabase().insertWithOnConflict("memberships", null, v, SQLiteDatabase.CONFLICT_IGNORE);
        if (result != -1) {
            getWritableDatabase().execSQL(
                    "INSERT INTO notifications(title,message,is_read) VALUES(?,?,0)",
                    new Object[]{"Group join request", "A student requested to join a study group"});
        }
        return result;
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
        return getWritableDatabase().insert("sessions_table", null, v);
    }

    public List<ResourceItem> getResources() {
        List<ResourceItem> out = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT id,title,subject,type,description,uri,owner_id FROM resources ORDER BY id DESC", null)) {
            while (c.moveToNext()) out.add(new ResourceItem(c.getInt(0), c.getString(1), c.getString(2),
                    c.getString(3), c.getString(4), c.getString(5), c.getInt(6)));
        }
        return out;
    }

    public long insertResource(ResourceItem r) {
        ContentValues v = new ContentValues();
        v.put("title", r.getTitle()); v.put("subject", r.getSubject()); v.put("type", r.getType());
        v.put("description", r.getDescription()); v.put("uri", r.getUri()); v.put("owner_id", r.getOwnerId());
        return getWritableDatabase().insert("resources", null, v);
    }

    public List<Discussion> getDiscussions() {
        List<Discussion> out = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT d.id,d.subject,d.title,d.body,d.owner_id,d.resolved,COUNT(r.id) " +
                        "FROM discussions d LEFT JOIN replies r ON r.discussion_id=d.id GROUP BY d.id ORDER BY d.id DESC", null)) {
            while (c.moveToNext()) out.add(new Discussion(c.getInt(0), c.getString(1), c.getString(2),
                    c.getString(3), c.getInt(4), c.getInt(5) == 1, c.getInt(6)));
        }
        return out;
    }

    public long insertDiscussion(Discussion d) {
        ContentValues v = new ContentValues();
        v.put("subject", d.getSubject()); v.put("title", d.getTitle()); v.put("body", d.getBody());
        v.put("owner_id", d.getOwnerId()); v.put("resolved", d.isResolved() ? 1 : 0);
        return getWritableDatabase().insert("discussions", null, v);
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
