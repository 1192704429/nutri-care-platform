package com.meals.api.controller;

import com.meals.api.common.BaseController;
import com.meals.api.common.ReturnMsg;
import com.meals.api.dto.IngredientsTypeDTO;
import com.meals.api.service.IngredientsTypeService;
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
* @description: 对外接口层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@RestController
@RequestMapping("/ingredientsType")
public class IngredientsTypeController extends BaseController<IngredientsTypeService, IngredientsTypeDTO> {


    @Override
    @Resource(name = "ingredientsTypeService")
    protected void setBaseService(IngredientsTypeService ingredientsTypeService) {
        this.baseService = ingredientsTypeService;
    }

    /**
    * 默认分页查询
    * @param ingredientsTypeDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody IngredientsTypeDTO ingredientsTypeDTO) {
        return ReturnMsg.ok(baseService.basePage(ingredientsTypeDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param ingredientsTypeDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody IngredientsTypeDTO ingredientsTypeDTO) {
        return ReturnMsg.ok(baseService.findList(ingredientsTypeDTO));
    }

    @Override
    protected void beforeSave(IngredientsTypeDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

