package com.meals.api.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.meals.api.common.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

/**
 * @description: 食品管理实体类
 * @author: wuming
 * @create: 2025.02.11 16:40:23
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Ingredients extends BaseEntity {

    /**
     * 食品编号
     */
    private Long id;
    /**
     * 食品名称
     */
    private String name;
    private String heat;
    private String protein;
    /**
     * 图片
     */
    private String img;
    /**
     * 备注
     */
    private String info;
    /**
     * 类型
     */
    private Long type;

    private Long userId;

    private Integer status;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
