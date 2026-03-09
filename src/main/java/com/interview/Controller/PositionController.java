package com.interview.Controller;

import com.interview.Service.PositionService;
import com.interview.pojo.Position;
import com.interview.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/position")
public class PositionController {

    @Autowired
    private PositionService positionService;

    /**
     * 岗位列表（支持搜索和筛选）
     * 请求方式：GET /position/list?keyword=Java&city=北京&page=1&pageNum=2;
     */
    @GetMapping("/list")
    public Result getPositionList(@RequestParam Map<String, Object> params
          //这个Map的详细步骤
            /*@RequestParam(required = false) String keyword,
            @RequestParam(required = false) String location,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize*/) {
        /*Map<String, Object> params = new HashMap<>();
        params.put("keyword", keyword);
        params.put("location", location);

        params.put("pageNum", pageNum);
        params.put("pageSize", pageSize);*/
        log.info("查询岗位列表，参数：{}", params);

        try {
            List<Position> positionList = positionService.getPositionList(params);
            return Result.success(positionList);
        } catch (Exception e) {
            log.error("查询岗位列表失败", e);
            return Result.error("查询失败");
        }
    }

    /**
     * 岗位详情
     * GET /position/{id}
     */
    @GetMapping("/{id}")
    public Result getPositionById(@PathVariable String id) {
        log.info("查询岗位详情，id：{}", id);

        Position position = positionService.getPositionById(id);
        if (position != null) {
            return Result.success(position);
        } else {
            return Result.error("岗位不存在");
        }
    }
}