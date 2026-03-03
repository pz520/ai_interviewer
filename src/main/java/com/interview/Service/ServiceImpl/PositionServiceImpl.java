package com.interview.Service.ServiceImpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.interview.Mapper.PositionMapper;
import com.interview.Service.PositionService;
import com.interview.pojo.Position;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;

@Service
public class PositionServiceImpl implements PositionService {

    @Autowired
    private PositionMapper positionMapper;

    @Override
    public List<Position> getPositionList(Map<String, Object> params) {
        // 创建查询条件
        QueryWrapper<Position> wrapper = new QueryWrapper<>();

        // 1. 关键词搜索（岗位名称或描述）
        String keyword = (String) params.get("keyword");
        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like("position_name", keyword)
                    .or()
                    .like("company_name", keyword));
        }

        // 2. 工作地点筛选
        String city = (String) params.get("city");
        if (StringUtils.hasText(city)) {
            wrapper.like("city",city);
        }

        // 3. 薪资范围筛选
        String salary = (String) params.get("salary");
        if (StringUtils.hasText(salary)) {
            wrapper.like("salary", salary);
        }

        // 4. 公司筛选
        String company = (String) params.get("company");
        if (StringUtils.hasText(company)) {
            wrapper.like("company", company);
        }




        // 5. 分页处理
        Integer pageNum = params.get("pageNum") == null ? 1 : Integer.parseInt(params.get("pageNum").toString());
        Integer pageSize = params.get("pageSize") == null ? 10 : Integer.parseInt(params.get("pageSize").toString());

        Page<Position> page = new Page<>(pageNum, pageSize);
        IPage<Position> positionPage = positionMapper.selectPage(page, wrapper);

        // 打印分页信息，验证是否生效
        System.out.println("===== 分页信息 =====");
        System.out.println("当前页: " + positionPage.getCurrent());
        System.out.println("每页条数: " + positionPage.getSize());
        System.out.println("总记录数: " + positionPage.getTotal());
        System.out.println("总页数: " + positionPage.getPages());
        System.out.println("当前页数据条数: " + positionPage.getRecords().size());
        System.out.println("===================");


        return positionPage.getRecords();
    }

    @Override
    public Position getPositionById(String id) {
        return positionMapper.selectById(id);
    }
}