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
 * 洗美预约：(BeautyWashAppointment)表实体类
 *
 */
@TableName("`beauty_wash_appointment`")
@Data
@EqualsAndHashCode(callSuper = false)
public class BeautyWashAppointment implements Serializable {

    // BeautyWashAppointment编号
    @TableId(value = "beauty_wash_appointment_id", type = IdType.AUTO)
    private Integer beauty_wash_appointment_id;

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
    // 预约时间
    @TableField(value = "`appointment_time`")
    private Timestamp appointment_time;
    // 预约备注
    @TableField(value = "`appointment_remarks`")
    private String appointment_remarks;




















			


	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
