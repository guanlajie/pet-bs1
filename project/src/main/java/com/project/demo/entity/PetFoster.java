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
 * 宠物寄养：(PetFoster)表实体类
 *
 */
@TableName("`pet_foster`")
@Data
@EqualsAndHashCode(callSuper = false)
public class PetFoster implements Serializable {

    // PetFoster编号
    @TableId(value = "pet_foster_id", type = IdType.AUTO)
    private Integer pet_foster_id;

    // 普通用户
    @TableField(value = "`ordinary_users`")
    private Integer ordinary_users;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 宠物分类
    @TableField(value = "`pet_classification`")
    private String pet_classification;
    // 宠物品种
    @TableField(value = "`pet_breed`")
    private String pet_breed;
    // 寄养时间
    @TableField(value = "`foster_time`")
    private Timestamp foster_time;
    // 领回时间
    @TableField(value = "`return_time`")
    private Timestamp return_time;
    // 寄养备注
    @TableField(value = "`foster_remarks`")
    private String foster_remarks;

    // 负责商家
    @TableField(value = "`shop_manager`")
    private Integer shop_manager;

    // 服务状态
    @TableField(value = "`service_status`")
    private String service_status;




















			


	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
