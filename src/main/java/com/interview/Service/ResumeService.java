package com.interview.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.interview.pojo.InterviewContext;

public interface ResumeService {
    void saveInterviewRecord(JsonNode root, InterviewContext context);
}
