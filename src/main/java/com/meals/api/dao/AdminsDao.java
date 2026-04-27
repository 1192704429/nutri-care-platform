package com.meals.api.dao;

import com.meals.api.common.BaseDao;
import com.meals.api.dto.AdminsDTO;
import com.meals.api.dto.DataVO;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @description: 管理员持久层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
public interface AdminsDao extends BaseDao<AdminsDTO> {

    @Select("select f.type_id,t.type_name name, count(*) value from foods f left join food_type t  on f.type_id =  t.id group by f.type_id")
    List<DataVO> echarts1();

    @Select("select stu_sex name ,count(*) value from student where stu_sex is not null group by stu_sex ")
    List<DataVO> echarts2();



}
