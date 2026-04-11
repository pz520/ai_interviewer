package com.interview.DTO;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class WeaknessDTO {
    private String evalData;
    private BigDecimal hireProbability;
    private String emotionTimeLine;
    private String overallRating;
    private String strengths;
    private String weaknesses;
    private String improvementPlan;
    private String summary;
    private LocalDateTime createTime;
    private String questionAnalysis;
    private String radarScores;
    private String position;
    private BigDecimal overallScore;
    private String benchmarkAnalysis;
    private String technicalAccuracy;
    private String knowledgeDepth;
}
