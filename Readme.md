# MASTER PROMPT — BRAIN BUDDY
## Premium Android Application | Software Construction & Development Semester Project

Act as a senior Android engineer, software architect, UI/UX designer, and software construction instructor. Build a complete, functional, visually impressive Android application for my university semester project.

Do not just give me an idea, wireframe, explanation, or basic prototype. I want a properly structured, runnable Android Studio project with a premium user interface, functional features, clean Java code, testing, and documentation.

You must follow every requirement below carefully.

---

# 1. PROJECT OVERVIEW

**Project Name:** Brain Buddy

**Project Type:** University Peer-Learning and Study Group Platform

**University:** Sir Syed University of Engineering and Technology (SSUET)

**Course:** Software Construction and Development (SC&D)

**Course Code:** SWE-312

**Primary Programming Language:** Java

**Development Environment:** Android Studio

**Layout Technology:** XML layouts with Material Design components

**Primary Goal:** Build a complete Android application that helps university students discover study partners, create study groups, organize study sessions, share educational resources, and collaborate academically.

This project must demonstrate practical implementation of every concept in my Software Construction and Development Lab Information Sheet (LIS).

The application should look like a premium startup product, not a typical university assignment.

# 2. MOST IMPORTANT REQUIREMENTS

Follow these rules throughout development:

1. Use Java as the primary programming language for all application logic.
2. Use Android Studio and standard Android XML layouts.
3. Do not use React Native, Flutter, Kotlin, or a web-only implementation as a substitute for the Android application.
4. Build actual functional screens, not static mockups.
5. Every major button, navigation item, form, search bar, filter, and action must work.
6. Use reusable Java classes, reusable UI components, interfaces, abstractions, and proper object-oriented programming principles.
7. Implement the SC&D lab topics practically inside the application.
8. Use a clean architecture with appropriate separation between UI, business logic, data models, repositories, and storage.
9. Ensure the application can run without requiring paid services or API keys.
10. Include realistic sample data so the application looks populated immediately after launch.
11. Include loading states, empty states, validation messages, error handling, and success feedback.
12. Do not leave major features as TODO comments or fake buttons.
13. Do not claim that a feature works unless its implementation is actually present.
14. Prefer a complete, reliable implementation over unnecessary complexity.

If you can also produce a responsive website-style preview of the application, use the same visual design system. However, the deliverable must remain a genuine Java Android application.

# 3. THE PRODUCT VISION

Brain Buddy is a centralized academic collaboration platform.

Students often struggle to find people who are studying the same subjects, prepare for examinations together, organize study sessions, or obtain help with difficult concepts.

Brain Buddy solves this problem by bringing study groups, student matching, academic discussions, study scheduling, and resource sharing into one application.

The experience should feel like a combination of a modern productivity platform, a student community, and a premium learning application.

The application should be suitable for a real university, not just a demonstration.

# 4. VISUAL DESIGN AND UI/UX REQUIREMENTS

Design the application before implementing its screens.

I want a polished, professional, visually consistent interface comparable to a high-quality startup product.

## Design direction

Use a modern academic productivity aesthetic.

- Primary color: deep indigo or midnight navy.
- Accent color: vibrant violet or electric blue.
- Background: soft off-white or very light cool gray.
- Cards: white surfaces with subtle borders and restrained shadows.
- Typography: clean, modern, highly readable.
- Corners: consistently rounded, approximately 14–20dp for cards.
- Spacing: generous and consistent.
- Icons: clean Material Symbols or Material Icons.
- Buttons: clear hierarchy, attractive states, and appropriate touch targets.
- Animations: subtle transitions, progress indicators, and micro-interactions where appropriate.

Avoid excessive gradients, random colors, oversized text, cluttered screens, excessive glassmorphism, and generic AI-generated dashboard designs.

Use gradients sparingly for the welcome screen, featured study groups, or selected highlights.

Create a cohesive design system containing reusable colors, typography, dimensions, shapes, buttons, text fields, cards, chips, and navigation components.

Use Material Design components where appropriate.

Ensure accessibility, readable contrast, responsive layouts, and support for different Android screen sizes.

## Navigation

Create a polished bottom navigation bar with these primary destinations:

1. Home
2. Discover
3. Study Groups
4. Schedule
5. Profile

Use a consistent top app bar where appropriate.

Notifications, resources, discussions, and settings should be accessible through relevant screens or contextual navigation.

Do not put every feature on the home screen. Keep the interface organized.

# 5. APPLICATION SCREENS

Build the following screens with complete layouts and functional interactions.

## A. Splash Screen and Onboarding

Create a branded splash screen with the Brain Buddy logo or a simple custom icon.

Include onboarding slides explaining:

- Find students who share your academic interests.
- Join collaborative study groups.
- Organize study sessions.
- Share resources and learn together.

Allow users to skip onboarding.

## B. Authentication

Implement:

- Login screen.
- Registration screen.
- Logout functionality.
- Input validation.
- Password visibility toggle.
- Appropriate error and success messages.
- Session persistence.

Provide a demo account or a guest/demo mode so the examiner can test the application immediately.

If university email verification is not connected to a real service, clearly identify it as a simulated or locally validated feature.

Do not pretend to perform real email verification.

## C. Student Profile

Each student profile should include:

- Name.
- Profile image or initials avatar.
- University.
- Degree program.
- Semester.
- Academic interests.
- Subjects being studied.
- Preferred study method: online, in-person, or both.
- Short biography.
- Study availability.

Allow users to edit their profile.

## D. Home Dashboard

Create an attractive dashboard showing:

- Personalized greeting.
- Current date.
- Search bar.
- Upcoming study sessions.
- Recommended study groups.
- Suggested study partners.
- Recently shared resources.
- Pending group invitations.
- Quick actions to create a group or schedule a session.

Use realistic sample content.

For example:

"Good evening, Shayan"

"Your next study session"

"Database Systems — SQL Joins"

"Today, 4:00 PM"

Include an empty state when the user has no upcoming sessions.

## E. Discover Screen

Allow students to discover:

- Study groups.
- Study partners.
- Academic subjects.
- Upcoming study sessions.
- Available study requests.

Include working search, filters, and sorting.

Filters can include subject, degree program, study mode, and availability.

## F. Study Groups

Implement complete study group management.

Users should be able to:

- Create a group.
- Edit groups they own.
- View group details.
- Join public groups.
- Request access to private groups.
- Approve or reject requests if they are group owners.
- Leave groups.
- View group members.
- Set a group description.
- Select a subject.
- Define a maximum member count.
- Choose public or private visibility.

Each group should have a details screen containing its description, subject, members, upcoming sessions, shared resources, and discussion area.

Validate membership limits and prevent duplicate join requests.

## G. Study Partner Matching

Create a student discovery and matching feature.

Recommend potential study partners based on:

- Shared subjects.
- Academic interests.
- Degree program.
- Preferred study mode.
- Compatible study availability.

Use a transparent, deterministic matching score implemented in Java.

For example, shared subjects should contribute more to the score than less important preferences.

Display a match percentage with a short explanation such as:

"Strong match — you both study DSA and Database Systems."

Do not use a fake AI API. Implement the matching algorithm locally and document how it works.

Users should be able to view student profiles and send, accept, or reject connection requests.

## H. Study Sessions and Calendar

Allow users to:

- Create a study session.
- Select a subject and study group.
- Enter a topic.
- Select a date and time.
- Set the study mode.
- Add a meeting location or meeting link.
- Join or leave a session.
- View upcoming and past sessions.
- Cancel sessions they created.

Validate dates and required fields.

Prevent duplicate participation.

Display sessions in an attractive upcoming-session list and calendar-style view.

Use local notifications where practical and request notification permission when required by the Android version.

## I. Academic Resources

Implement a resource-sharing feature.

Students should be able to:

- Add a resource title.
- Select its subject.
- Choose its type.
- Add a description.
- Attach a document or PDF through Android's file picker.
- Save resource metadata.
- View resources.
- Search and filter resources.
- Open locally accessible documents.
- Remove their own resources.

Use Android's Storage Access Framework for document selection.

Handle missing files, unsupported formats, and permission errors gracefully.

Clearly distinguish a locally stored resource from a remotely uploaded resource. Do not claim cloud sharing unless a real backend is implemented.

## J. Discussions and Study Requests

Provide subject-based discussion boards.

Users should be able to:

- Create a discussion post.
- Ask academic questions.
- Reply to posts.
- View replies.
- Create a request for study assistance.
- Respond to study requests.
- Mark a question as resolved.
- Delete their own posts.

Use realistic examples involving Data Structures, OOP, Databases, Artificial Intelligence, and Software Engineering.

Implement proper validation and ownership checks.

## K. Notifications

Create an in-app notification center.

Generate notifications for events such as:

- Group join requests.
- Accepted or rejected requests.
- New study sessions.
- Session changes.
- New discussion replies.
- Connection requests.

Allow users to mark notifications as read and clear them.

Only describe a notification as a real Android push notification if that functionality is actually implemented.

## L. Profile and Settings

Include:

- Edit profile.
- Manage academic interests.
- Notification preferences.
- Theme preferences if supported.
- About Brain Buddy.
- Privacy information.
- Logout.

Persist relevant settings across application restarts.

# 6. DATABASE AND ARCHITECTURE

Build a maintainable application rather than putting all logic inside Activities.

Use an architecture appropriate for a Java Android application.

Suggested structure:

- `activities/` — Activity entry points.
- `fragments/` — Major navigation screens.
- `adapters/` — RecyclerView adapters.
- `models/` — Student, StudyGroup, StudySession, Resource, Discussion, Reply, Connection, and Notification models.
- `repositories/` — Data access and repository interfaces.
- `database/` — Database entities, DAOs, and database configuration.
- `services/` — Background tasks and notification-related logic.
- `utils/` — Validation, date utilities, constants, and formatting.
- `interfaces/` — Callbacks and contracts.
- `workers/` — Appropriate background work.
- `res/layout/` — XML layouts.
- `res/drawable/` — Shapes and visual assets.
- `res/values/` — Colors, strings, themes, and dimensions.
- `test/` — Unit tests.

You may improve this structure when necessary.

Use Room with its Java annotation-processing configuration, or SQLiteOpenHelper if a simpler implementation is more appropriate. Choose one local database approach and implement it consistently.

Persist users, groups, memberships, sessions, resources, discussion posts, replies, connections, and notifications wherever appropriate.

Use repository interfaces so the UI is not tightly coupled to database implementation details.

Use RecyclerView for dynamic lists and avoid creating one layout manually for every repeated item.

Implement database operations away from the main UI thread.

Use Java model classes with clear responsibilities.

Avoid unnecessary global mutable state, duplicate code, giant Activities, magic numbers, and deeply nested conditional logic.

# 7. MANDATORY SC&D LAB TOPICS

This section is critical. Every listed topic must be implemented practically and documented.

Do not merely mention these topics in the README. Implement them in the code and demonstrate how they work.

## Lab 1 — Git Commit, Push, Pull, and Version Control

Implement a proper version control workflow using Git and GitHub.

Requirements:

- Initialize a Git repository.
- Create a meaningful `.gitignore` for Android Studio.
- Organize commits by feature or development milestone.
- Document commit, push, pull, branch, and merge workflows.
- Explain how repository history helps track changes and recover earlier versions.
- Include a README with Git setup instructions.

Do not claim to have pushed to GitHub unless you actually have repository access and have completed the operation.

## Lab 2 — GitHub Repository Integration

Use GitHub to host the source code when repository access is available.

Document how to clone the repository and open the project in Android Studio.

Include instructions for syncing changes and resolving basic merge conflicts.

The lab sheet mentions Eclipse repository integration, but the actual semester application must use Android Studio. Implement the equivalent Git and GitHub workflow using Android Studio's Git integration or the terminal.

## Lab 3 — Concurrency and Multithreading

Demonstrate concurrent operations through meaningful application features.

Examples:

- Calculate study partner matching scores in a background task.
- Search or process a large collection of academic resources.
- Load and filter sample academic data without blocking the interface.
- Perform database work on background threads.

Use Java concurrency mechanisms appropriately, such as `ExecutorService`, `Thread`, and `Handler` when relevant.

Include an explicit, easy-to-understand concurrency demonstration screen or developer diagnostics screen.

Show how background work keeps the UI responsive.

## Lab 4 — Thread Start, Sleep, and Stop Operations

Create a controlled demonstration of a study-session countdown or background study timer.

It must demonstrate:

- Starting a worker thread.
- Pausing or delaying periodic work using `Thread.sleep()` where appropriate.
- Safely stopping the worker.
- Handling interruption.
- Updating the UI on the main thread.

Use `interrupt()`, cooperative cancellation, or an equivalent safe mechanism.

Do not use deprecated `Thread.stop()`.

If a separate thread lifecycle demonstration is necessary to explicitly explain start, sleep, and stop concepts, include a controlled demonstration that uses safe cancellation and documents why forcibly stopping threads is unsafe.

## Lab 5 — Inter-Thread Communication and Synchronization

Implement a producer-consumer style demonstration related to academic notifications or a study-session queue.

For example:

- One worker produces study reminders.
- Another worker consumes queued reminders.
- A synchronized queue coordinates the work.
- The UI displays produced and processed events.

Use appropriate Java mechanisms such as `BlockingQueue`, synchronized methods, or `wait()` and `notifyAll()` where suitable.

Document how the threads communicate and avoid race conditions.

Do not introduce synchronization that has no purpose.

## Lab 6 — Locks, Blocked Resources, and Deadlock

Provide a dedicated concurrency laboratory demonstration inside the application.

Create two worker tasks that access shared resources.

Implement:

1. A synchronized or lock-protected shared resource.
2. A demonstration where one worker must wait while another owns the resource.
3. A controlled, recoverable demonstration of how inconsistent lock acquisition order can create a deadlock.
4. A safe version that avoids deadlock by acquiring resources in a consistent order or using a suitable timeout.

The deadlock demonstration must be isolated from normal application operations.

Never allow the application UI thread to deadlock.

Use background threads, bounded waits, cancellation, and cleanup so the demonstration cannot permanently freeze the app.

Include a clear explanation of the resource ownership, waiting state, and deadlock prevention strategy.

## Lab 7 — Open-Ended Application Development

The main Brain Buddy application fulfills this open-ended requirement.

The project must demonstrate a complete real-world problem, usable interface, multiple interacting components, persistent data, and a meaningful software design.

Do not treat this as a separate placeholder screen.

## Lab 8 — Generic Classes and Methods

Implement meaningful Java generics.

For example, create a reusable generic repository interface or a typed result wrapper:

`Result<T>`

The result wrapper can represent successful data, an error, or a loading result where appropriate.

Alternatively, implement a reusable generic queue for study tasks.

Requirements:

- Use meaningful type parameters.
- Demonstrate generic methods or generic classes.
- Avoid unnecessary raw types.
- Use compile-time type safety.
- Demonstrate the implementation in at least one real feature.
- Add unit tests for generic behavior.

Do not create a generic class that is never used.

## Lab 9 — Mutability and Immutability

Apply mutability and immutability concepts to the data model.

For example:

- Use immutable identifiers for students, groups, and sessions.
- Prefer immutable value objects where appropriate.
- Protect collections from unintended external modification.
- Use defensive copies when necessary.
- Clearly define which entities require mutable state and why.
- Demonstrate controlled state changes through methods rather than unrestricted field access.

Add tests verifying important immutability guarantees.

Explain the difference between mutable entities and immutable value objects in the documentation.

## Lab 10 — Abstract Data Types

Implement at least two meaningful abstract data types, such as:

- A FIFO queue for pending study tasks or notification processing.
- A set or collection abstraction for unique group membership.
- A stack for undoable local actions if appropriate.

Define operations through interfaces or clearly encapsulated classes.

For example, a queue should expose meaningful operations such as enqueue, dequeue, peek, and isEmpty.

Integrate the chosen structures into real application behavior or the concurrency demonstration.

Do not use a built-in collection and merely rename it an abstract data type. Demonstrate the abstraction, its contract, and its implementation.

Include appropriate unit tests.

## Lab 11 — Test-Driven Development and JUnit

Use JUnit for automated unit testing.

Write tests for important application logic, including:

- Input validation.
- Student matching calculations.
- Group membership limits.
- Duplicate join-request prevention.
- Study-session date validation.
- Generic result handling.
- Abstract data type operations.
- Thread-safe queue behavior.
- Exception-handling scenarios.

Where practical, demonstrate test-driven development by following this sequence:

1. Write a failing test for a requirement.
2. Implement the smallest change to make it pass.
3. Refactor the implementation.
4. Run the tests again.

Use appropriate JUnit dependencies and distinguish local JVM unit tests from Android instrumentation tests.

Provide the exact command or Android Studio steps to execute the test suite.

Do not claim tests pass unless they have actually been run.

## Lab 12 — Exception Handling and Fault Tolerance

Implement robust exception handling throughout the application.

Handle:

- Invalid input.
- Database failures.
- Missing resource files.
- Invalid dates.
- File access errors.
- Interrupted threads.
- Failed background operations.
- Unexpected empty or unavailable data.

Use meaningful exception types, appropriate `try-catch-finally` blocks, validation, and resource cleanup.

Do not catch every exception and silently ignore it.

Do not expose internal stack traces to ordinary users.

Provide user-friendly error messages and a reliable way to recover from recoverable failures.

Include tests for relevant error conditions.

## Lab 13 — Good Coding Practices and Optimization

Apply clean coding principles throughout the codebase.

Requirements:

- Single-responsibility classes.
- Meaningful naming.
- Reusable methods.
- Appropriate interfaces and abstractions.
- Consistent formatting.
- Avoidance of duplicate logic.
- Separation of UI and business logic.
- Efficient RecyclerView usage.
- Background database operations.
- Appropriate collection selection.
- Safe thread lifecycle management.
- No unnecessary memory retention.
- No hardcoded secrets.
- No unnecessary database queries.
- No blocking operations on the UI thread.

Use comments to explain important decisions, not to describe every obvious line.

Document important design choices and optimizations.

## Lab 14 — Open-Ended Development and Demonstration

Include an examiner-friendly section or developer menu that makes it easy to demonstrate the SC&D concepts.

The demonstration interface should include:

- A thread lifecycle demonstration.
- A producer-consumer synchronization demonstration.
- A controlled lock and deadlock demonstration.
- A generic class demonstration.
- An abstract data type demonstration.
- Access to test execution instructions and relevant documentation.

This section should be separate from the ordinary student experience. It should not clutter the main dashboard.

---

# 8. DEMONSTRATION OF LAB TOPICS

Create a `LAB_IMPLEMENTATION.md` document containing a table with:

- Lab number.
- Topic.
- Exact Java class or interface implementing it.
- File path.
- How it is used in Brain Buddy.
- How the examiner can demonstrate it.
- Related test class, where applicable.

Every topic must point to actual implementation files.

Do not invent file paths or claim implementation exists before creating it.

The README must also include a section explaining the relationship between the project and the SC&D course requirements.

# 9. DATA AND DEMO EXPERIENCE

Populate the app with realistic, internally consistent sample data.

Include sample students, subjects, study groups, study sessions, discussions, and academic resources.

Use fictional student records and clearly identify demo content.

Suggested subjects:

- Object-Oriented Programming.
- Data Structures and Algorithms.
- Database Systems.
- Software Construction and Development.
- Artificial Intelligence.
- Operating Systems.
- Software Engineering.

Example groups:

- DSA Problem Solvers.
- Database Exam Preparation.
- Java OOP Study Circle.
- AI and Machine Learning Learners.

Example session:

Subject: Database Systems

Topic: SQL Joins

Mode: Online

Status: Upcoming

Allow the examiner to explore the application immediately without creating a large amount of data manually.

Persist user-created data locally and provide a controlled way to reset demo data if needed.

# 10. OFFLINE FUNCTIONALITY

The core application should work offline after installation.

Use a local database and local demo data.

Do not make the main application dependent on Firebase, a paid API, or a server that I do not have.

If you add optional online functionality, keep it separate and document the required setup.

Clearly distinguish locally simulated actions from real network operations.

# 11. TECHNICAL QUALITY REQUIREMENTS

Use a stable Android SDK configuration compatible with the dependencies selected.

Provide all necessary project configuration files.

Include:

- `settings.gradle` or the appropriate Gradle settings file.
- Root Gradle configuration where required.
- App-level Gradle configuration.
- `AndroidManifest.xml`.
- Java source files.
- XML layouts.
- Colors, strings, themes, dimensions, and drawable resources.
- Database configuration.
- Required dependencies.
- Unit tests.
- README.
- Lab implementation mapping.
- Build and execution instructions.

Use valid package names and consistent naming conventions.

Do not mix incompatible library versions.

Avoid deprecated APIs where practical.

Do not include API keys, passwords, or credentials.

Ensure the project can be opened and built in Android Studio.

# 12. HOW I WANT YOU TO WORK

Follow these stages in order.

## Stage 1 — Project Architecture

First, provide:

- Final feature list.
- Application architecture.
- Database schema.
- Screen navigation structure.
- Java class structure.
- Mapping of every lab topic to an implementation.
- Dependency choices.

Keep the architecture practical for a university semester project.

## Stage 2 — Design System and UI

Design the complete UI before implementing the business logic.

Create the splash screen, onboarding, authentication, home dashboard, discovery screens, group details, study partner profiles, session scheduling, resources, discussions, notifications, and profile settings.

Use consistent spacing, typography, icons, colors, and reusable components.

Prioritize the home dashboard and study group discovery experience.

The UI must be attractive enough to present during a university project demonstration.

## Stage 3 — Core Application

Implement the application in a working sequence:

1. Project setup and navigation.
2. Models and repositories.
3. Local database and demo data.
4. Authentication and profiles.
5. Study groups and membership.
6. Study partner matching.
7. Study sessions.
8. Resources and discussions.
9. Notifications.
10. Settings and persistence.

## Stage 4 — SC&D Laboratory Features

Implement the multithreading, thread lifecycle, synchronization, blocked resources, deadlock demonstration, generics, immutability, abstract data types, JUnit tests, exception handling, and code optimization requirements.

Integrate these concepts into meaningful features wherever possible.

Keep potentially dangerous concurrency demonstrations isolated and safely cancellable.

## Stage 5 — Testing and Verification

Build the project and run the available tests.

Fix compilation errors, missing resources, dependency problems, broken navigation, and runtime issues.

Verify that the important buttons and user workflows function correctly.

Check that database operations do not block the UI thread.

Verify that background workers can be stopped and cleaned up safely.

If you cannot execute Android Studio or the required build environment, explicitly tell me what remains unverified instead of claiming success.

## Stage 6 — Final Delivery

Deliver the complete source project.

Provide:

- The complete Android Studio project directory.
- A downloadable ZIP of the project if file generation is supported.
- A README with setup and execution instructions.
- A `LAB_IMPLEMENTATION.md` mapping all required topics to source files.
- A testing guide.
- A project demonstration script for the examiner.
- A short explanation of the architecture.
- A list of implemented features and any remaining limitations.

# 13. PROJECT PRESENTATION

Prepare a demonstration sequence suitable for a university examiner.

The sequence should demonstrate:

1. Launching the app and navigating the dashboard.
2. Creating a study group.
3. Searching for study partners.
4. Scheduling a study session.
5. Adding an academic resource.
6. Posting a discussion question.
7. Demonstrating background processing.
8. Demonstrating synchronization and producer-consumer communication.
9. Demonstrating the controlled deadlock scenario and its prevention.
10. Explaining generics, mutability, and abstract data types.
11. Running JUnit tests.
12. Explaining exception handling and clean architecture.
13. Showing the Git workflow and lab mapping.

For each step, explain what the examiner should observe and which Java files are responsible.

# 14. FINAL ACCEPTANCE CRITERIA

The project is complete only when:

- It is a genuine Java Android application.
- Its interface is polished and consistent.
- Its core features work.
- Data persists locally.
- The code is organized and maintainable.
- All lab topics have concrete implementations.
- Unit tests and test instructions are provided.
- Threading demonstrations are safe and understandable.
- Error handling is meaningful.
- The project builds successfully, or any environment-related limitation is explicitly documented.
- The examiner can trace every lab requirement to specific implementation files.
- The project is ready for me to open, study, explain, and demonstrate.

**Begin with Stage 1, then continue implementing the project in manageable stages. Do not stop after giving me the plan. If you have access to a coding workspace, create the actual project files and continue until the implementation is complete. If output or context limits prevent completion in one response, preserve the project structure and continue from the last completed stage without replacing working code with pseudocode.**

Remember: I need a visually impressive, functional Android app and a technically defensible SC&D project—not just a beautiful design or a list of suggested features.

---

# IMPLEMENTED PROJECT

## Build and run

1. Open **C:\Users\VaMp!r3\Desktop\Brain Buddy** in Android Studio.
2. Allow Gradle sync to download Android Gradle Plugin 8.7.3 and dependencies.
3. Select an Android API 35 emulator or a device running Android 7.0+.
4. Run the `app` configuration.
5. Use the demo login or choose **Continue as demo student**.

The app uses a local SQLite database and no API keys or paid services. Data is persisted in `brain_buddy.db`.

## Test

Run local JVM tests:

```powershell
.\gradlew.bat test
```

Or use Android Studio:

1. Open `app/src/test/java/com/brainbuddy/app`.
2. Right-click a test class and choose **Run**.
3. View results in the Gradle test runner.

## Examiner demonstration

1. Launch and enter demo mode.
2. Create a study group from Home or Study Groups.
3. Open Discover and inspect deterministic matching scores.
4. Schedule a study session.
5. Open a group to request access and reach resource/discussion actions.
6. Open Profile and then **SC&D Laboratory**.
7. Run countdown, producer-consumer, safe lock and bounded timeout demonstrations.
8. Run JUnit tests and show `LAB_IMPLEMENTATION.md`.

See `LAB_IMPLEMENTATION.md` for the exact source mapping for all fourteen SC&D lab topics.

## Repository workflow

```powershell
git init
git add .
git commit -m "Build Brain Buddy application"
git branch -M main
git remote add origin <your-github-repository-url>
git push -u origin main
git pull --rebase origin main
git checkout -b feature/new-feature
```

Do not push unless you have a repository and credentials. Git history is local in this workspace and no GitHub remote has been claimed.