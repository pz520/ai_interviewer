package com.interview.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("weakness")
public class Weakness {
    private String id;
    private String userName;
    private String phone;
    private String interviewId;
    private String userId;
    private String aiSessionId;
    private String initData;
    private String evalData;
    private String speechAnalysis;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String fusionData;
    private BigDecimal hireProbability;
    private BigDecimal challengeProgress;
    private String hint;
    private String overallRating;
    private String strengths;
    private String weaknesses;
    private String improvementPlan;
    private String summary;
    private String questionAnalysis;
    private String radarScores;
    private String emotionTimeLine;
    private String position;
    private BigDecimal overallScore;
    private int status;
    private LocalDateTime createTime;
    private String challengeDifficulty;
    private String panel;
    private String lang;
    private String trackCoverage;
    private String coverageRadar;
    private String questionTrace;
    private String benchmarkAnalysis;
    private String technicalAccuracy;
    private String knowledgeDepth;
    private String roleMatch;
}