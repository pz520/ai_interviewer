package com.interview.Service;

import com.interview.pojo.Position;
import java.util.List;
import java.util.Map;

public interface PositionService {
    // 岗位列表（支持搜索、筛选）
    List<Position> getPositionList(Map<String, Object> params);

    // 岗位详情
    Position getPositionById(String id);
}