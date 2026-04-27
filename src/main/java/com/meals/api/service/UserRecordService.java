package com.meals.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.meals.api.dto.UserRecordDTO;
import java.util.List;
/**
* @description: 饮食日志业务层接口
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
public interface UserRecordService extends IService<UserRecordDTO> {

    /**
    * 默认分页方法
    * @param userRecordDTO
    * @return
    */
    Page<UserRecordDTO> basePage(UserRecordDTO userRecordDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param userRecordDTO
    * @return
    */
    List<UserRecordDTO> findList(UserRecordDTO userRecordDTO);

}
