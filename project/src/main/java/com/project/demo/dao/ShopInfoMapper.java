package com.project.demo.dao;

import com.project.demo.dao.base.BaseMapper;
import com.project.demo.entity.ShopInfo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商家店铺信息：(ShopInfo)表数据库访问层
 */
@Mapper
public interface ShopInfoMapper extends BaseMapper<ShopInfo> {
}
