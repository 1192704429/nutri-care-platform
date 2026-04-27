package com.meals.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.meals.api.dao.IngredientsTypeDao;
import com.meals.api.dto.IngredientsTypeDTO;
import com.meals.api.service.IngredientsTypeService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 业务层实现类
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Service("ingredientsTypeService")
public class IngredientsTypeServiceImpl extends ServiceImpl<IngredientsTypeDao, IngredientsTypeDTO> implements IngredientsTypeService {

    @Override
    public Page<IngredientsTypeDTO> basePage(IngredientsTypeDTO ingredientsTypeDTO) {
        if (null != ingredientsTypeDTO.getCurrent() && null != ingredientsTypeDTO.getPageSize())
            ingredientsTypeDTO.setCurrent((ingredientsTypeDTO.getCurrent() - 1) * ingredientsTypeDTO.getPageSize());
        List<IngredientsTypeDTO> list = this.baseMapper.findList(ingredientsTypeDTO);
        int count = this.baseMapper.findPageCount(ingredientsTypeDTO);
        Page<IngredientsTypeDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<IngredientsTypeDTO> findList(IngredientsTypeDTO ingredientsTypeDTO) {
        return this.baseMapper.findList(ingredientsTypeDTO);
    }

}
