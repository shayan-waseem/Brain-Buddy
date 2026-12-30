# Brain Buddy — SC&D Lab Implementation Map

| Lab | Topic | Exact implementation | File path | How used | Exam demonstration | Test |
|---|---|---|---|---|---|---|
| 1 | Git version control | Git repository and ignore rules | `.gitignore`, project history | Tracks source and feature milestones | Run `git status`, `git log`, create branch, commit | — |
| 2 | GitHub integration | Android Studio/terminal Git workflow | `Readme.md` | Clone, pull, branch and merge instructions | Clone/open in Android Studio | — |
| 3 | Concurrency | Worker executors and matching/respository work | `repositories/BrainBuddyRepository.java`, `utils/MatchingScore.java` | Database and matching work away from UI thread | Open Discover or SC&D Laboratory | — |
| 4 | Thread start, sleep, stop | Cooperative countdown | `activities/LabActivity.java` | Starts, sleeps and interrupts a study countdown | SC&D Laboratory > Start countdown, then Stop | — |
| 5 | Inter-thread communication | BlockingQueue producer-consumer | `concurrency/ProducerConsumerDemo.java`, `concurrency/TaskQueue.java` | Produces/consumes reminder events safely | SC&D Laboratory > Producer-consumer | — |
| 6 | Locks and deadlock | Reentrant locks with bounded acquisition | `concurrency/LockDemo.java` | Safe ordered locking and timeout-based recovery | SC&D Laboratory > Safe Lock / Timeout Demo | — |
| 7 | Open-ended development | Complete offline application | all `activities` and `fragments` | Real academic collaboration workflows | Use the normal bottom navigation | — |
| 8 | Generic classes | `Result<T>` and `TaskQueue<T>` | `utils/Result.java`, `concurrency/TaskQueue.java` | Typed async outcomes and FIFO tasks | SC&D Laboratory and JUnit tests | `ResultTest`, `TaskQueueTest` |
| 9 | Mutability/immutability | Immutable `Student`; defensive copied lists | `models/Student.java` | Student subjects/interests cannot be changed externally | Inspect class and tests | `MatchingScoreTest` |
| 10 | Abstract data types | FIFO TaskQueue contract | `concurrency/TaskQueue.java` | Queue operations enqueue/dequeue/peek/isEmpty/size | Lab output plus unit test | `TaskQueueTest` |
| 11 | TDD and JUnit | JVM unit tests | `app/src/test/java/com/brainbuddy/app/` | Validates pure application rules | `.\gradlew.bat :app:testDebugUnitTest` or Android Studio test gutter | Listed test classes |
| 12 | Exception handling | Validation and bounded thread/file operations | `utils/Validation.java`, resource editor, lock demo | Friendly errors and safe cleanup | Invalid forms, file picker, stop demo | `ValidationTest` |
| 13 | Clean coding | MVC-style separation | `activities`, `fragments`, `repositories`, `database`, `models` | UI, data access and business logic are separated | Inspect architecture and navigate app | — |
| 14 | Demonstration interface | Examiner developer menu | `activities/LabActivity.java`, `fragment_profile.xml` | Separate SC&D demonstration UI | Profile > SC&D Laboratory | — |
