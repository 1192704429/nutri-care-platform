package com.meals.api.controller;

import com.meals.api.common.BaseController;
import com.meals.api.common.ReturnMsg;
import com.meals.api.dto.SuggestDTO;
import com.meals.api.service.SuggestService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.meals.api.common.BaseSelectEntity;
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
* @description: 意见反馈对外接口层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@RestController
@RequestMapping("/suggest")
public class SuggestController extends BaseController<SuggestService, SuggestDTO> {

    @Autowired
    private StudentService studentService;

    @Override
    @Resource(name = "suggestService")
    protected void setBaseService(SuggestService suggestService) {
        this.baseService = suggestService;
    }

    /**
    * 默认分页查询
    * @param suggestDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody SuggestDTO suggestDTO) {
        return ReturnMsg.ok(baseService.basePage(suggestDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param suggestDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody SuggestDTO suggestDTO) {
        return ReturnMsg.ok(baseService.findList(suggestDTO));
    }

    @Override
    protected void beforeSave(SuggestDTO entity) throws Exception {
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

