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
 * 领养申请：(ApplicationForAdoption)表实体类
 *
 */
@TableName("`application_for_adoption`")
@Data
@EqualsAndHashCode(callSuper = false)
public class ApplicationForAdoption implements Serializable {

    // ApplicationForAdoption编号
    @TableId(value = "application_for_adoption_id", type = IdType.AUTO)
    private Integer application_for_adoption_id;

    // 宠物名称
    @TableField(value = "`pet_name`")
    private String pet_name;
    // 宠物种类
    @TableField(value = "`pet_species`")
    private String pet_species;
    // 宠物年龄
    @TableField(value = "`pet_age`")
    private String pet_age;
    // 宠物体重
    @TableField(value = "`pet_weight`")
    private String pet_weight;
    // 普通用户
    @TableField(value = "`ordinary_users`")
    private Integer ordinary_users;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 申请时间
    @TableField(value = "`application_time`")
    private Timestamp application_time;
    // 申请备注
    @TableField(value = "`application_remarks`")
    private String application_remarks;





    // 审核状态
    @TableField(value = "examine_state")
    private String examine_state;



    // 审核回复
    @TableField(value = "examine_reply")
    private String examine_reply;












				// 来源表
	@TableField(value = "source_table")
	private String source_table;
	
	// 来源ID
	@TableField(value = "source_id")
	private Integer source_id;
	
	// 来源用户ID
	@TableField(value = "source_user_id")
	private Integer source_user_id;
	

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
