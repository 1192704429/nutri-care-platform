package com.meals.api.controller;

import com.meals.api.common.BaseController;
import com.meals.api.common.ReturnMsg;
import com.meals.api.dto.StudentDTO;
import com.meals.api.service.StudentService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.meals.api.common.BaseSelectEntity;
import java.util.ArrayList;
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
* @description: 用户表对外接口层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@RestController
@RequestMapping("/student")
public class StudentController extends BaseController<StudentService, StudentDTO> {

    @Autowired
    private TeachersService teachersService;

    @Override
    @Resource(name = "studentService")
    protected void setBaseService(StudentService studentService) {
        this.baseService = studentService;
    }

    /**
    * 默认分页查询
    * @param studentDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody StudentDTO studentDTO) {
        return ReturnMsg.ok(baseService.basePage(studentDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param studentDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody StudentDTO studentDTO) {
        return ReturnMsg.ok(baseService.findList(studentDTO));
    }

    @Override
    protected void beforeSave(StudentDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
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


    @PostMapping(value = "/login")
    public ReturnMsg login(@RequestBody StudentDTO studentDTO) {
       studentDTO.setPassword(decrypt(studentDTO.getPassword()));
        return ReturnMsg.ok(baseService.findList(studentDTO));
    }

    public static String decrypt(String encryptedPassword) {
        StringBuilder decrypted = new StringBuilder();
        int offset = 3; // 偏移量，需与加密时一致
        for (int i = 0; i < encryptedPassword.length(); i++) {
            char c = encryptedPassword.charAt(i);
            int charCode = (int) c;
            charCode = (charCode - offset + 128) % 128;
            decrypted.append((char) charCode);
        }
        return decrypted.toString();
    }

}

