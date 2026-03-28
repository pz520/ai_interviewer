package com.interview.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.interview.pojo.InterviewRecord;
import org.apache.ibatis.annotations.Mapper;

// Mapper
@Mapper
public interface InterviewRecordMapper extends BaseMapper<InterviewRecord> {
}