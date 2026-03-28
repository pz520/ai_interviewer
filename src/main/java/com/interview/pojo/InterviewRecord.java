package com.interview.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// 实体类
@Data
@TableName("interview_record")
public class InterviewRecord {
    private String id;
    private String userName;//用户名
    private String phone;
    private String interviewId;
    private String userId;
    private String aiSessionId;
    private String initData;      // 初始化配置
    private String evalData;      // 雷达图结果
    private String speechAnalysis; // 语音分析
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
    private String emotionTimeline;
    private int status;
    private LocalDateTime createTime;
}

