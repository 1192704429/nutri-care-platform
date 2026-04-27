package com.meals.api.controller;

import com.meals.api.common.BaseController;
import com.meals.api.common.ReturnMsg;
import com.meals.api.dto.AdminsDTO;
import com.meals.api.dto.DataVO;
import com.meals.api.service.AdminsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import com.meals.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;
import java.util.Date;
/**
* @description: 管理员对外接口层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@RestController
@RequestMapping("/admins")
public class AdminsController extends BaseController<AdminsService, AdminsDTO> {


    @Override
    @Resource(name = "adminsService")
    protected void setBaseService(AdminsService adminsService) {
        this.baseService = adminsService;
    }

    /**
    * 默认分页查询
    * @param adminsDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody AdminsDTO adminsDTO) {
        return ReturnMsg.ok(baseService.basePage(adminsDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param adminsDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody AdminsDTO adminsDTO) {
        return ReturnMsg.ok(baseService.findList(adminsDTO));
    }

    @Override
    protected void beforeSave(AdminsDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }


    @GetMapping(value = "/echarts")
    public ReturnMsg echarts() {
        List<DataVO> foodType = baseService.echarts1();
        List<DataVO> userSex = baseService.echarts2();
        for (DataVO sex : userSex) {
            if(sex.getName().equals("0")) {
                sex.setName("男");
            }else{
                sex.setName("女");
            }
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("foodType",foodType);
        hashMap.put("userSex",userSex);
        return ReturnMsg.ok(hashMap);
    }



}

