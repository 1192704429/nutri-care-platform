package com.meals.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.meals.api.dao.UserRecordDao;
import com.meals.api.dto.UserRecordDTO;
import com.meals.api.service.UserRecordService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 饮食日志业务层实现类
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Service("userRecordService")
public class UserRecordServiceImpl extends ServiceImpl<UserRecordDao, UserRecordDTO> implements UserRecordService {

    @Override
    public Page<UserRecordDTO> basePage(UserRecordDTO userRecordDTO) {
        if (null != userRecordDTO.getCurrent() && null != userRecordDTO.getPageSize())
            userRecordDTO.setCurrent((userRecordDTO.getCurrent() - 1) * userRecordDTO.getPageSize());
        List<UserRecordDTO> list = this.baseMapper.findList(userRecordDTO);
        int count = this.baseMapper.findPageCount(userRecordDTO);
        Page<UserRecordDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<UserRecordDTO> findList(UserRecordDTO userRecordDTO) {
        return this.baseMapper.findList(userRecordDTO);
    }

}
