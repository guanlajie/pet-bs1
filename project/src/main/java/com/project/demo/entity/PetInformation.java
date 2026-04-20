package com.project.demo.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serializable;
import java.sql.Timestamp;


/**
 * 宠物信息：(PetInformation)表实体类
 *
 */
@TableName("`pet_information`")
@Data
@EqualsAndHashCode(callSuper = false)
public class PetInformation implements Serializable {

    // PetInformation编号
    @TableId(value = "pet_information_id", type = IdType.AUTO)
    private Integer pet_information_id;

    // 宠物名称
    @TableField(value = "`pet_name`")
    private String pet_name;
    // 宠物分类
    @TableField(value = "`pet_classification`")
    private String pet_classification;
    // 宠物品种
    @TableField(value = "`pet_breed`")
    private String pet_breed;
    // 领养状态
    @TableField(value = "`adoption_status`")
    private String adoption_status;
    // 宠物年龄
    @TableField(value = "`pet_age`")
    private String pet_age;
    // 宠物体重
    @TableField(value = "`pet_weight`")
    private String pet_weight;
    // 健康状态
    @TableField(value = "`health_status`")
    private String health_status;
    // 宠物图片
    @TableField(value = "`pet_pictures`")
    private String pet_pictures;
    // 宠物简介
    @TableField(value = "`pet_profile`")
    private String pet_profile;

    // 发布用户ID
    @TableField(value = "user_id")
    private Integer user_id;



    // 收藏数
    @TableField(value = "collect_len")
    private Integer collect_len;
















		// 申请领养限制次数
	@TableField(value = "application_for_adoption_limit_times")
	private String application_for_adoption_limit_times;
	
			


	// 负责商家
	@TableField(value = "shop_manager")
	private Integer shopManager;

	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
