package com.meals.api.entity;

import com.meals.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 用户表实体类
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Student extends BaseEntity {

    /**
    * 编号
    */
    private Long id;
    /**
    * 姓名
    */
    private String stuName;
    /**
    * 年龄
    */
    private Integer stuAge;
    /**
    * 性别
    */
    private Integer stuSex;
    /**
    * 联系方式
    */
    private String stuPhone;
    /**
    * 家庭住址
    */
    private String stuAddress;

    /**
    * 照片
    */
    private String stuImg;
    /**
    * 登录密码
    */
    private String password;
    /**
    * 登录用户名
    */
    private String username;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 职业
    */
    private String job;
    /**
    * 既往病史
    */
    private String medicalHistory;
    /**
    * 家族病史
    */
    private String familyHistory;
    /**
    * 诱因记录
    */
    private String incentiveRecord;
    /**
    * 既往治疗情况
    */
    private String previousTreatment;
    /**
    * 过敏史
    */
    private String allergy;
    /**
    * 营养师
    */
    private Long teacherId;


}
