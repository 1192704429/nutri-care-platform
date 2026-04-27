package com.meals.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.meals.api.entity. FoodPlan;
import lombok.Data;
import lombok.ToString;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
* @description: 膳食计划数据传输层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Data
@ToString
@TableName("food_plan")
public class FoodPlanDTO extends FoodPlan {

    /**
    * 所属时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField(exist = false)
    private Date dayTime;
    /**
    * 营养师姓名
    */
    @TableField(exist = false)
    private String teaName;
    /**
    * 用户姓名
    */
    @TableField(exist = false)
    private String stuName;
    /**
    * 照片
    */
    @TableField(exist = false)
    private String stuImg;

}
