package com.project.demo.dao;

import com.project.demo.dao.base.BaseMapper;
import com.project.demo.entity.PetInformation;
import org.apache.ibatis.annotations.Mapper;

/**
 * 宠物信息：(PetInformation)Mapper接口
 *
 */
@Mapper
public interface PetInformationMapper extends BaseMapper<PetInformation>{

}
