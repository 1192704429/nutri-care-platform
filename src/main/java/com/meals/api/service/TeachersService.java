package com.meals.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.meals.api.dto.TeachersDTO;
import java.util.List;
/**
* @description: 营养师业务层接口
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
public interface TeachersService extends IService<TeachersDTO> {

    /**
    * 默认分页方法
    * @param teachersDTO
    * @return
    */
    Page<TeachersDTO> basePage(TeachersDTO teachersDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param teachersDTO
    * @return
    */
    List<TeachersDTO> findList(TeachersDTO teachersDTO);

}
