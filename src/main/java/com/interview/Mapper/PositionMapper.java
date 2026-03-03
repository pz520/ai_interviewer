package com.interview.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.interview.pojo.Position;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PositionMapper extends BaseMapper<Position> {

    /**
     * 根据关键词和城市搜索职位
     * URL示例：/position/list?keyword=Java&city=北京&pageNum=1&pageSize=10
     */
   /* @Select("SELECT id, position_name as positionName, company_name as companyName, city, salary " +
            "FROM position " +
            "WHERE (#{keyword} IS NULL OR #{keyword} = '' " +
            "   OR position_name LIKE CONCAT('%', #{keyword}, '%') " +
            "   OR company_name LIKE CONCAT('%', #{keyword}, '%')) " +
            "AND (#{city} IS NULL OR #{city} = '' OR city = #{city}) " +
            "ORDER BY id DESC " +
            "LIMIT #{offset}, #{pageSize}")
    List<Position> searchPositions(@Param("keyword") String keyword,
                                   @Param("city") String city,
                                   @Param("offset") int offset,
                                   @Param("pageSize") int pageSize);

    /**
     * 查询总条数（用于分页）
     */
  /*  @Select("SELECT COUNT(*) FROM position " +
            "WHERE (#{keyword} IS NULL OR #{keyword} = '' " +
            "   OR position_name LIKE CONCAT('%', #{keyword}, '%') " +
            "   OR company_name LIKE CONCAT('%', #{keyword}, '%')) " +
            "AND (#{city} IS NULL OR #{city} = '' OR city = #{city})")
    long countPositions(@Param("keyword") String keyword,
                        @Param("city") String city);*/
}