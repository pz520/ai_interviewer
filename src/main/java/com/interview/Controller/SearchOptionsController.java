package com.interview.Controller;

import com.interview.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@Slf4j
public class SearchOptionsController {

    /**
     * 获取搜索选项
     * GET /api/search/options
     */
    @GetMapping("/options")
    public Result getSearchOptions() {
        Map<String, Object> options = new HashMap<>();

        // category 可选值
        List<Map<String, String>> categories = Arrays.asList(
                createOption("all", "全部类型"),
                createOption("recruitment", "招聘信息"),
                createOption("job_intro", "岗位介绍"),
                createOption("quiz", "面试题库"),
                createOption("knowledge", "岗位知识库")
        );
        options.put("category", categories);

        // track 可选值
        List<Map<String, String>> tracks = Arrays.asList(
                createOption("all", "全部方向"),
                createOption("java", "Java后端"),
                createOption("python", "Python后端"),
                createOption("frontend", "前端"),
                createOption("algorithm", "算法")
        );
        options.put("track", tracks);


        // 分页限制
        options.put("page_size", 50);
        options.put("page", 1);
        options.put("q","自填关键词，不能为空");


        return Result.success(options);
    }

    private Map<String, String> createOption(String value, String label) {
        Map<String, String> option = new HashMap<>();
        option.put("value", value);
        option.put("label", label);
        return option;
    }
}