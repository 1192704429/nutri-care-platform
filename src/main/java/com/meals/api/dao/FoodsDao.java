package com.meals.api.dao;

import com.meals.api.common.BaseDao;
import com.meals.api.dto.FoodsDTO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @description: 食谱管理持久层
* @author: wuming
* @create: 2025.02.11 16:40:23
*/
public interface FoodsDao extends BaseDao<FoodsDTO> {

}
