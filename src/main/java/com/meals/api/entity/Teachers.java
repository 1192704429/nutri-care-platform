package com.meals.api.entity;

import com.meals.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 营养师实体类
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Teachers extends BaseEntity {

    /**
    * 营养师编号
    */
    private Long id;
    /**
    * 账号
    */
    private String username;
    /**
    * 密码
    */
    private String password;
    /**
    * 姓名
    */
    private String teaName;
    /**
    * 年龄
    */
    private Integer teaAge;
    /**
    * 性别
    */
    private Integer teaSex;
    private Integer status;
    /**
    * 简介
    */
    private String teaInfo;
    /**
    * 联系方式
    */
    private String teaTel;
    /**
    * 头像
    */
    private String teaImg;
    /**
    * 营养师证书
    */
    private String certificate;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 邮箱
    */
    private String mail;


}
