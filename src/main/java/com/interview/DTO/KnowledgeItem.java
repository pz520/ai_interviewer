package com.interview.DTO;

import lombok.Data;

import java.util.List;

// 每个知识条目
@Data
public class KnowledgeItem {
    private String id;
    private String title;
    private String content;
    private String track;
    private String source;
    private String concept;
    private String definition;
    private String mechanism;
    private String solution;
    private String pitfalls;
    private String followUps;
    private String rubric;
    private List<String> allTags;
}
