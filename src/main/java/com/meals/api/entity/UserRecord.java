package com.meals.api.entity;

import com.meals.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 饮食日志实体类
* @author: wuming
* @create: 2025.03.01 12:15:17
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserRecord extends BaseEntity {

    /**
    * 日志编号
    */
    private Long id;
    /**
    * 所属用户
    */
    private Long userId;
    /**
    * 饮食内容
    */
    private String content;
    private String ingredients;
    /**
    * 所属时间
    */
    private String dayTime;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
