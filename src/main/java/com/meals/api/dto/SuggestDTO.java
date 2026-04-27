package com.meals.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.meals.api.entity. Suggest;
import lombok.Data;
import lombok.ToString;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
* @description: 意见反馈数据传输层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Data
@ToString
@TableName("suggest")
public class SuggestDTO extends Suggest {

    /**
    * 姓名
    */
    @TableField(exist = false)
    private String stuName;
    /**
    * 照片
    */
    @TableField(exist = false)
    private String stuImg;

}
