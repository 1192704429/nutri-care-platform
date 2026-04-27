package com.meals.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.meals.api.dto.AdminsDTO;
import com.meals.api.dto.DataVO;

import java.util.List;
/**
* @description: 管理员业务层接口
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
public interface AdminsService extends IService<AdminsDTO> {

    /**
    * 默认分页方法
    * @param adminsDTO
    * @return
    */
    Page<AdminsDTO> basePage(AdminsDTO adminsDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param adminsDTO
    * @return
    */
    List<AdminsDTO> findList(AdminsDTO adminsDTO);

    List<DataVO> echarts1();

    List<DataVO> echarts2();
}
