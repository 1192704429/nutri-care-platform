package com.meals.api.controller;

import com.meals.api.common.BaseController;
import com.meals.api.common.ReturnMsg;
import com.meals.api.dto.FoodPlanDTO;
import com.meals.api.service.FoodPlanService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.meals.api.common.BaseSelectEntity;
import java.util.ArrayList;
import com.meals.api.service.StudentService;
import com.meals.api.dto.StudentDTO;
import com.meals.api.service.UserRecordService;
import com.meals.api.dto.UserRecordDTO;
import com.meals.api.service.TeachersService;
import com.meals.api.dto.TeachersDTO;
import javax.annotation.Resource;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.meals.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;
import java.util.Date;
/**
* @description: 膳食计划对外接口层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@RestController
@RequestMapping("/foodPlan")
public class FoodPlanController extends BaseController<FoodPlanService, FoodPlanDTO> {

    @Autowired
    private StudentService studentService;
    @Autowired
    private UserRecordService userRecordService;
    @Autowired
    private TeachersService teachersService;

    @Override
    @Resource(name = "foodPlanService")
    protected void setBaseService(FoodPlanService foodPlanService) {
        this.baseService = foodPlanService;
    }

    /**
    * 默认分页查询
    * @param foodPlanDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody FoodPlanDTO foodPlanDTO) {
        return ReturnMsg.ok(baseService.basePage(foodPlanDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param foodPlanDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody FoodPlanDTO foodPlanDTO) {
        return ReturnMsg.ok(baseService.findList(foodPlanDTO));
    }

    @Override
    protected void beforeSave(FoodPlanDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    @GetMapping("/all/student")
    public ReturnMsg allStudent() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<StudentDTO> dtos = studentService.list();
            for (StudentDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getStuName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

    @GetMapping("/all/userRecord")
    public ReturnMsg allUserRecord() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<UserRecordDTO> dtos = userRecordService.list();
            for (UserRecordDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getDayTime() + "");
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

    @GetMapping("/all/teachers")
    public ReturnMsg allTeachers() {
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

