package com.meals.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.meals.api.entity. Teachers;
import lombok.Data;
import lombok.ToString;

/**
* @description: 营养师数据传输层
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Data
@ToString
@TableName("teachers")
public class TeachersDTO extends Teachers {


}
