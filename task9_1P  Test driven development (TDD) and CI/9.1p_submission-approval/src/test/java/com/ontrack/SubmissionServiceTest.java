package com.ontrack;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class SubmissionServiceTest {
    // Declare the service object to be tested
    SubmissionService service;

    @Before
    public void setUp() {
        // Initialize the SubmissionService instance before each test
        service = new SubmissionService();
        // Add a submission with ID "123" to set up test data
        service.addSubmission("123");
    }

    @Test
    public void testApproveSubmissionChangesStatusToGreen() {
        // Call the method to approve the submission with ID "123"
        service.approveSubmission("123");

        // Intentionally expect the wrong status to force test failure
        assertEquals("blue", service.getSubmissionStatus("123"));
        // The actual status after approval is "green", so this will fail
    }
}
