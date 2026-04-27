package com.meals.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.meals.api.dto.FoodPlanDTO;
import java.util.List;
/**
* @description: 膳食计划业务层接口
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
public interface FoodPlanService extends IService<FoodPlanDTO> {

    /**
    * 默认分页方法
    * @param foodPlanDTO
    * @return
    */
    Page<FoodPlanDTO> basePage(FoodPlanDTO foodPlanDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param foodPlanDTO
    * @return
    */
    List<FoodPlanDTO> findList(FoodPlanDTO foodPlanDTO);

}
