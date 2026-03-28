package com.interview.Service.ServiceImpl;

import com.fasterxml.jackson.databind.JsonNode;
import com.interview.Mapper.InterviewRecordMapper;

import com.interview.Service.ResumeService;
import com.interview.pojo.InterviewContext;
import com.interview.pojo.InterviewRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
@Slf4j
@Service
public class ResumeServiceImpl implements ResumeService {

    @Autowired
    private InterviewRecordMapper recordMapper;

    @Override
    public void saveInterviewRecord(JsonNode data, InterviewContext context) {
        log.info("========== saveInterviewRecord 被调用 ==========");
        log.info("收到的JSON: {}",data);

        InterviewRecord record = new InterviewRecord();

        // 基础信息
        /*record.setId(UUID.randomUUID().toString());
        record.setUserId(context.getUserName());  // 这里应该是 userId，不是 userName

        record.setInterviewId(context.getInterviewId());*/

        // 1. 先写死测试数据（等前端联调时再换成context里的）
        record.setId(UUID.randomUUID().toString());
        record.setUserName("测试用户");  // 写死

        record.setInterviewId("test_interview_" + System.currentTimeMillis());
        record.setUserId("test_user_001");  // 写死
        record.setAiSessionId("test_ai_001");  // 写死

        // 关键！所有数据都在 data 节点里
        //JsonNode data = root.get("data");

        if (data != null) {
            // 1. 雷达图打分 - 字段名是 radar_scores，不是 eval！
            if (data.has("radar_scores")) {
                JsonNode radarScores = data.get("radar_scores");
                record.setEvalData(radarScores.toString());
                log.info("雷达图数据: {}", radarScores);
            }

            // 2. 整体评级
            if (data.has("overall_rating")) {
                record.setOverallRating(data.get("overall_rating").asText());
            }

            // 3. 录取概率 - 字段名是 pass_probability，不是 hire_probability！
            if (data.has("pass_probability")) {
                String probStr = data.get("pass_probability").asText().replace("%", "");
                BigDecimal prob = new BigDecimal(probStr).divide(new BigDecimal(100));
                record.setHireProbability(prob);
            }

            // 4. 优势
            if (data.has("strengths")) {
                record.setStrengths(data.get("strengths").toString());
            }

            // 5. 劣势
            if (data.has("weaknesses")) {
                record.setWeaknesses(data.get("weaknesses").toString());
            }

            // 6. 改进建议
            if (data.has("improvement_plan")) {
                record.setImprovementPlan(data.get("improvement_plan").toString());
            }

            // 7. 总结
            if (data.has("summary")) {
                record.setSummary(data.get("summary").asText());
            }

            // 8. 语音分析（如果存在）
            if (data.has("speech_analysis")) {
                record.setSpeechAnalysis(data.get("speech_analysis").toString());
            }

            // 9. 情绪画像（如果存在）
            if (data.has("fusion")) {
                record.setFusionData(data.get("fusion").toString());
            }

            // 10. 挑战进度（如果存在）
            if (data.has("challenge_progress")) {
                record.setChallengeProgress(data.get("challenge_progress").decimalValue());
            }

            // 11. 提问提示（如果存在）
            if (data.has("hint")) {
                record.setHint(data.get("hint").asText());
            }
        }

        // 情绪时间线在根节点
        if (data.has("emotion_timeline")) {
            record.setEmotionTimeline(data.get("emotion_timeline").toString());
        }

        // 设置时间
        record.setCreateTime(LocalDateTime.now());
        record.setStatus(1);

        // 插入数据库
        recordMapper.insert(record);

        log.info("面试记录保存成功 - 用户: {}",
                context.getUserName());
    }
}
