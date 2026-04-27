package com.meals.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.meals.api.dao.FoodPlanDao;
import com.meals.api.dto.FoodPlanDTO;
import com.meals.api.service.FoodPlanService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 膳食计划业务层实现类
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Service("foodPlanService")
public class FoodPlanServiceImpl extends ServiceImpl<FoodPlanDao, FoodPlanDTO> implements FoodPlanService {

    @Override
    public Page<FoodPlanDTO> basePage(FoodPlanDTO foodPlanDTO) {
        if (null != foodPlanDTO.getCurrent() && null != foodPlanDTO.getPageSize())
            foodPlanDTO.setCurrent((foodPlanDTO.getCurrent() - 1) * foodPlanDTO.getPageSize());
        List<FoodPlanDTO> list = this.baseMapper.findList(foodPlanDTO);
        int count = this.baseMapper.findPageCount(foodPlanDTO);
        Page<FoodPlanDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<FoodPlanDTO> findList(FoodPlanDTO foodPlanDTO) {
        return this.baseMapper.findList(foodPlanDTO);
    }

}
