package com.interview.Service.ServiceImpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.interview.Mapper.CareerMapper;
import com.interview.Service.CareerService;
import com.interview.pojo.Career;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CareerServiceImpl implements CareerService {

    @Autowired
    private CareerMapper careerMapper;

    @Override
    public Career getCareer(String name) {
        QueryWrapper<Career> wrapper = new QueryWrapper<>();

        wrapper.eq("career_name",name);

        return careerMapper.selectOne(wrapper);

    }
}
