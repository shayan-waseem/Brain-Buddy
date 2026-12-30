package com.brainbuddy.app;

import org.junit.Test;
import com.brainbuddy.app.models.Student;
import com.brainbuddy.app.utils.MatchingScore;
import java.util.Arrays;
import static org.junit.Assert.*;

public class MatchingScoreTest {
    @Test public void sharedSubjectsIncreaseScore() {
        Student current = new Student(1, "A", "BSSE", 6,
                Arrays.asList("Database Systems", "Data Structures"), Arrays.asList("AI"), "Both", "Evening", "");
        Student candidate = new Student(2, "B", "BSSE", 6,
                Arrays.asList("Database Systems", "Data Structures"), Arrays.asList("AI"), "Both", "Evening", "");
        assertTrue(MatchingScore.calculate(current, candidate) >= 90);
    }

    @Test public void unrelatedCandidatesRemainBelowStrongMatch() {
        Student current = new Student(1, "A", "BSSE", 6,
                Arrays.asList("Physics"), Arrays.asList("Music"), "Online", "Morning", "");
        Student candidate = new Student(2, "B", "BSCS", 2,
                Arrays.asList("History"), Arrays.asList("Chess"), "In-person", "Evening", "");
        assertTrue(MatchingScore.calculate(current, candidate) < 40);
    }
}
