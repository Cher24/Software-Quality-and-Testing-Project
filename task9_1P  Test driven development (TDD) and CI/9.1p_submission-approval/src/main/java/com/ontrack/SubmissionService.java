package com.ontrack;

import java.util.HashMap;
import java.util.Map;

public class SubmissionService {
    // Map to store submission IDs and their current status as a string
    private Map<String, String> submissionStatus = new HashMap<>();

    // Adds a new submission with the given ID and sets its status to "blue"
    // "blue" represents a submission that is not yet approved
    public void addSubmission(String id) {
        submissionStatus.put(id, "blue");  // blue means not yet approved
    }

    // Approves a submission if it exists by changing its status to "green"
    // "green" represents an approved submission
    public void approveSubmission(String id) {
        if (submissionStatus.containsKey(id)) {
            submissionStatus.put(id, "green");  // green means approved
        }
    }

    // Returns the current status of a submission by its ID
    // If the submission ID does not exist, returns "not found"
    public String getSubmissionStatus(String id) {
        return submissionStatus.getOrDefault(id, "not found");
    }
}