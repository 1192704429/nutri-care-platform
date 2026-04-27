package com.meals.api.entity;

import com.meals.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 实体类
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class IngredientsType extends BaseEntity {

    /**
    * 分类编号
    */
    private Long id;
    /**
    * 分类标题
    */
    private String typeName;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
