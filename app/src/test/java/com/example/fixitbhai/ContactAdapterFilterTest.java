package com.example.fixitbhai;

import org.junit.Test;

import java.util.regex.Pattern;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ContactAdapterFilterTest {

    private static final Pattern DIGITS_ONLY_PATTERN = Pattern.compile("[^0-9]");

    @Test
    public void testDigitsOnlyPatternReplacement() {
        String phone1 = "+91 98765-43210";
        String phone2 = "09876543210";

        String digits1 = DIGITS_ONLY_PATTERN.matcher(phone1).replaceAll("");
        String digits2 = DIGITS_ONLY_PATTERN.matcher(phone2).replaceAll("");

        assertEquals("919876543210", digits1);
        assertEquals("09876543210", digits2);
        assertTrue(digits1.contains("9876543210"));
    }
}