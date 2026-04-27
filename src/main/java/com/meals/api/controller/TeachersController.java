package com.meals.api.controller;

import com.meals.api.common.BaseController;
import com.meals.api.common.ReturnMsg;
import com.meals.api.dto.TeachersDTO;
import com.meals.api.service.TeachersService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.meals.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;
import java.util.Date;
/**
* @description: 营养师对外接口层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@RestController
@RequestMapping("/teachers")
public class TeachersController extends BaseController<TeachersService, TeachersDTO> {


    @Override
    @Resource(name = "teachersService")
    protected void setBaseService(TeachersService teachersService) {
        this.baseService = teachersService;
    }

    /**
    * 默认分页查询
    * @param teachersDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody TeachersDTO teachersDTO) {
        return ReturnMsg.ok(baseService.basePage(teachersDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param teachersDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody TeachersDTO teachersDTO) {
        return ReturnMsg.ok(baseService.findList(teachersDTO));
    }

    @Override
    protected void beforeSave(TeachersDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

