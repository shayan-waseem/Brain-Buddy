package com.brainbuddy.app.utils;

import com.brainbuddy.app.models.Student;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public final class MatchingScore {
    private MatchingScore() {}

    public static int calculate(Student current, Student candidate) {
        int score = 0;
        Set<String> subjects = new HashSet<>();
        for (String subject : current.getSubjects()) subjects.add(subject.toLowerCase(Locale.US));
        for (String subject : candidate.getSubjects()) {
            if (subjects.contains(subject.toLowerCase(Locale.US))) score += 18;
        }
        score = Math.min(score, 54);

        Set<String> interests = new HashSet<>();
        for (String interest : current.getInterests()) interests.add(interest.toLowerCase(Locale.US));
        for (String interest : candidate.getInterests()) {
            if (interests.contains(interest.toLowerCase(Locale.US))) score += 10;
        }
        if (current.getDegree().equals(candidate.getDegree())) score += 12;
        if (current.getMode().equals(candidate.getMode())
                || "Both".equals(current.getMode()) || "Both".equals(candidate.getMode())) score += 14;
        if (current.getAvailability().equals(candidate.getAvailability())) score += 10;
        return Math.min(score, 100);
    }
}
