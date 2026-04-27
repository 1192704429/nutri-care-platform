package com.meals.api.controller;

import com.meals.api.common.BaseController;
import com.meals.api.common.ReturnMsg;
import com.meals.api.dto.FoodTypeDTO;
import com.meals.api.service.FoodTypeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
/**
* @description: 食谱分类对外接口层
* @author: wuming
* @create: 2025.02.11 16:40:23
*/
@RestController
@RequestMapping("/foodType")
public class FoodTypeController extends BaseController<FoodTypeService, FoodTypeDTO> {


    @Override
    @Resource(name = "foodTypeService")
    protected void setBaseService(FoodTypeService foodTypeService) {
        this.baseService = foodTypeService;
    }

    /**
    * 默认分页查询
    * @param foodTypeDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody FoodTypeDTO foodTypeDTO) {
        return ReturnMsg.ok(baseService.basePage(foodTypeDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param foodTypeDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody FoodTypeDTO foodTypeDTO) {
        return ReturnMsg.ok(baseService.findList(foodTypeDTO));
    }

    @Override
    protected void beforeSave(FoodTypeDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

