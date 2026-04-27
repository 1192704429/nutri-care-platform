package com.meals.api.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.meals.api.common.BaseController;
import com.meals.api.common.ReturnMsg;
import com.meals.api.common.util.LocalDateTimeUtils;
import com.meals.api.dto.UserRecordDTO;
import com.meals.api.service.UserRecordService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.meals.api.common.BaseSelectEntity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import com.meals.api.service.StudentService;
import com.meals.api.dto.StudentDTO;
import javax.annotation.Resource;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.meals.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;
import java.util.Date;
/**
* @description: 饮食日志对外接口层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@RestController
@RequestMapping("/userRecord")
public class UserRecordController extends BaseController<UserRecordService, UserRecordDTO> {

    @Autowired
    private StudentService studentService;

    @Override
    @Resource(name = "userRecordService")
    protected void setBaseService(UserRecordService userRecordService) {
        this.baseService = userRecordService;
    }

    /**
    * 默认分页查询
    * @param userRecordDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody UserRecordDTO userRecordDTO) {
        return ReturnMsg.ok(baseService.basePage(userRecordDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param userRecordDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody UserRecordDTO userRecordDTO) {
        return ReturnMsg.ok(baseService.findList(userRecordDTO));
    }

    @Override
    protected void beforeSave(UserRecordDTO entity) throws Exception {
        String time = LocalDateTimeUtils.formatTime(LocalDateTime.now(), LocalDateTimeUtils.yyyy_MM_dd);
        LambdaQueryWrapper<UserRecordDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserRecordDTO::getDayTime, time).eq(UserRecordDTO::getUserId, entity.getUserId());
        int count = this.baseService.count(queryWrapper);
        if (count > 0) {
            throw new Exception("用户今日饮食日志数据已存在~");
        }
        entity.setDayTime(time);
        entity.setCreateTime(new Date());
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

}

