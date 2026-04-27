package com.meals.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.meals.api.entity. UserRecord;
import lombok.Data;
import lombok.ToString;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
* @description: 饮食日志数据传输层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Data
@ToString
@TableName("user_record")
public class UserRecordDTO extends UserRecord {

    /**
    * 姓名
    */
    @TableField(exist = false)
    private String stuName;
    /**
    * 年龄
    */
    @TableField(exist = false)
    private Integer stuAge;
    /**
    * 性别
    */
    @TableField(exist = false)
    private Integer stuSex;
    /**
    * 照片
    */
    @TableField(exist = false)
    private String stuImg;

}
