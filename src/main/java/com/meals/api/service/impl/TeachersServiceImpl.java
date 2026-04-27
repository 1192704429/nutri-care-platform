package com.meals.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.meals.api.dao.TeachersDao;
import com.meals.api.dto.TeachersDTO;
import com.meals.api.service.TeachersService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 营养师业务层实现类
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Service("teachersService")
public class TeachersServiceImpl extends ServiceImpl<TeachersDao, TeachersDTO> implements TeachersService {

    @Override
    public Page<TeachersDTO> basePage(TeachersDTO teachersDTO) {
        if (null != teachersDTO.getCurrent() && null != teachersDTO.getPageSize())
            teachersDTO.setCurrent((teachersDTO.getCurrent() - 1) * teachersDTO.getPageSize());
        List<TeachersDTO> list = this.baseMapper.findList(teachersDTO);
        int count = this.baseMapper.findPageCount(teachersDTO);
        Page<TeachersDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<TeachersDTO> findList(TeachersDTO teachersDTO) {
        return this.baseMapper.findList(teachersDTO);
    }

}
