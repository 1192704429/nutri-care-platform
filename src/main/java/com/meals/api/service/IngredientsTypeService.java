package com.meals.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.meals.api.dto.IngredientsTypeDTO;
import java.util.List;
/**
* @description: 业务层接口
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
public interface IngredientsTypeService extends IService<IngredientsTypeDTO> {

    /**
    * 默认分页方法
    * @param ingredientsTypeDTO
    * @return
    */
    Page<IngredientsTypeDTO> basePage(IngredientsTypeDTO ingredientsTypeDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param ingredientsTypeDTO
    * @return
    */
    List<IngredientsTypeDTO> findList(IngredientsTypeDTO ingredientsTypeDTO);

}
