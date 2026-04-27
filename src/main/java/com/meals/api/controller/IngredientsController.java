package com.meals.api.controller;

import com.meals.api.common.BaseController;
import com.meals.api.common.BaseSelectEntity;
import com.meals.api.common.ReturnMsg;
import com.meals.api.dto.FoodTypeDTO;
import com.meals.api.dto.IngredientsDTO;
import com.meals.api.dto.IngredientsTypeDTO;
import com.meals.api.entity.IngredientsType;
import com.meals.api.service.IngredientsService;
import com.meals.api.service.IngredientsTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
* @description: 食品管理对外接口层
* @author: wuming
* @create: 2025.02.11 16:40:23
*/
@RestController
@RequestMapping("/ingredients")
public class IngredientsController extends BaseController<IngredientsService, IngredientsDTO> {


    @Autowired
    private IngredientsTypeService ingredientsTypeService;

    @Override
    @Resource(name = "ingredientsService")
    protected void setBaseService(IngredientsService ingredientsService) {
        this.baseService = ingredientsService;
    }

    /**
    * 默认分页查询
    * @param ingredientsDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody IngredientsDTO ingredientsDTO) {
        return ReturnMsg.ok(baseService.basePage(ingredientsDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param ingredientsDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody IngredientsDTO ingredientsDTO) {
        return ReturnMsg.ok(baseService.findList(ingredientsDTO));
    }

    @Override
    protected void beforeSave(IngredientsDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }


    @GetMapping("/all/type")
    public ReturnMsg allFoodType() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<IngredientsTypeDTO> dtos = ingredientsTypeService.list();
        for (IngredientsTypeDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getTypeName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }


}

