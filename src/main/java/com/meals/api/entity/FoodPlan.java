package com.meals.api.entity;

import com.meals.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 膳食计划实体类
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class FoodPlan extends BaseEntity {

    /**
    * 计划编号
    */
    private Long id;
    /**
    * 所属用户
    */
    private Long userId;
    /**
    * 所属饮食日志
    */
    private Long recordId;
    /**
    * 营养师
    */
    private Long teacherId;
    /**
    * 膳食计划
    */
    private String info;
    private String ingredients;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
