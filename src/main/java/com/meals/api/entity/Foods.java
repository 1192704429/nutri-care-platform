package com.meals.api.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.meals.api.common.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;
/**
* @description: 食谱管理实体类
* @author: wuming
* @create: 2025.02.11 16:40:23
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Foods extends BaseEntity {

    /**
    * 主键ID
    */
    private Long id;
    /**
    * 食谱名称
    */
    private String foodName;
    /**
    * 食谱简介
    */
    private String foodInfo;
    /**
    * 食谱详情
    */
    private String foodContent;
    /**
    * 封面图片
    */
    private String bannerImg;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 食谱分类
    */
    private Long typeId;

    /**
    * 详细图片
    */
    private String imgs;
    /**
    * 用户编号
    */
    private Long userId;
    /**
    * 状态
    */
    private Integer status;


}
