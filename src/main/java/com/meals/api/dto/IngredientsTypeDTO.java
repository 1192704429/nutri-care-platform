package com.meals.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.meals.api.entity. IngredientsType;
import lombok.Data;
import lombok.ToString;

/**
* @description: 数据传输层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Data
@ToString
@TableName("ingredients_type")
public class IngredientsTypeDTO extends IngredientsType {


}
