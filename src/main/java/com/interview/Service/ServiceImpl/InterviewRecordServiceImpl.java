package com.interview.Service.ServiceImpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.interview.Mapper.InterviewRecordMapper;
import com.interview.Service.InterviewRecordService;
import com.interview.pojo.InterviewRecord;
import com.interview.pojo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class InterviewRecordServiceImpl implements InterviewRecordService {

    @Autowired
    private InterviewRecordMapper interviewRecordMapper;

    @Override
    public Result getInterviewRecordByUserName(String userName){
        QueryWrapper<InterviewRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_name",userName);
        List<Map<String,Object>> list =  interviewRecordMapper.selectMaps(queryWrapper);
        return Result.success(list);

    }
}
