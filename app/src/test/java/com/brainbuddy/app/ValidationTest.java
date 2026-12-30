package com.brainbuddy.app;

import org.junit.Test;
import com.brainbuddy.app.utils.Validation;
import static org.junit.Assert.*;

public class ValidationTest {
    @Test public void rejectsBlankRequiredValue() {
        assertTrue(Validation.isBlank("  "));
        assertFalse(Validation.isBlank("Database Systems"));
    }

    @Test public void acceptsCommonEmailDomainsAndValidatesPassword() {
        assertTrue(Validation.validEmail("student@ssuet.edu.pk"));
        assertTrue(Validation.validEmail("learner@example.org"));
        assertFalse(Validation.validEmail("not-an-email"));
        assertTrue(Validation.validPassword("123456"));
        assertFalse(Validation.validPassword("123"));
    }

    @Test public void validatesMemberLimit() {
        assertTrue(Validation.validMemberLimit(10));
        assertFalse(Validation.validMemberLimit(1));
        assertFalse(Validation.validMemberLimit(51));
    }
}
