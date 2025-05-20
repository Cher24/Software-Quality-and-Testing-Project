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
        service.approveSubmission("123");  // This method doesn’t exist yet (your note)
        
        // Verify that after approval, the submission status is "green"
        assertEquals("green", service.getSubmissionStatus("123"));
    }
}
