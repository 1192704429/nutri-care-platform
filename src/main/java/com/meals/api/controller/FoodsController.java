package com.meals.api.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.meals.api.common.BaseController;
import com.meals.api.common.BaseSelectEntity;
import com.meals.api.common.ReturnMsg;
import com.meals.api.dto.*;
import com.meals.api.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @description: 食谱管理对外接口层
 * @author: wuming
 * @create: 2025.02.11 16:40:23
 */
@RestController
@RequestMapping("/foods")
public class FoodsController extends BaseController<FoodsService, FoodsDTO> {

    @Autowired
    private FoodTypeService foodTypeService;

    @Autowired
    private TeachersService teachersService;


    @Override
    @Resource(name = "foodsService")
    protected void setBaseService(FoodsService foodsService) {
        this.baseService = foodsService;
    }

    /**
     * 默认分页查询
     *
     * @param foodsDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody FoodsDTO foodsDTO) {
        Page<FoodsDTO> dtoPage = baseService.basePage(foodsDTO);
        return ReturnMsg.ok(dtoPage);
    }



    /**
     * 根据XML中的sql语句进行查询
     *
     * @param foodsDTO
     * @return
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody FoodsDTO foodsDTO) {
        List<FoodsDTO> baseServiceList = baseService.findList(foodsDTO);
        return ReturnMsg.ok(baseServiceList);
    }


    @Override
    protected void beforeSave(FoodsDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    @GetMapping("/index")
    public ReturnMsg indexFood() {
        FoodsDTO foodsDTO = new FoodsDTO();
        foodsDTO.setStatus(1);
        foodsDTO.setCurrent(1);
        foodsDTO.setPageSize(6);
        return ReturnMsg.ok(baseService.findList(foodsDTO));
    }


    @GetMapping("/all/foodType")
    public ReturnMsg allFoodType() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<FoodTypeDTO> dtos = foodTypeService.list();
        for (FoodTypeDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getTypeName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }



    @GetMapping("/all/users")
    public ReturnMsg allUsers() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<TeachersDTO> dtos = teachersService.list();
        for (TeachersDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getTeaName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

}

