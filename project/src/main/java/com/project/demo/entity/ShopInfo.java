package com.project.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 商家店铺信息：(ShopInfo)表实体类
 */
@TableName("`shop_info`")
@Data
@EqualsAndHashCode(callSuper = false)
public class ShopInfo implements Serializable {

    // 店铺信息ID
    @TableId(value = "shop_info_id", type = IdType.AUTO)
    private Integer shop_info_id;

    // 店铺名称
    @TableField("`shop_name`")
    private String shop_name;

    // 店铺地址
    @TableField("`shop_address`")
    private String shop_address;

    // 服务介绍
    @TableField("`service_intro`")
    private String service_intro;

    // 资质证明图片
    @TableField("`qualification`")
    private String qualification;

    // 联系电话
    @TableField("`contact_phone`")
    private String contact_phone;

    // 审核状态
    @TableField("examine_state")
    private String examine_state;

    // 用户ID
    @TableField("user_id")
    private Integer user_id;

    // 更新时间
    @TableField("update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField("create_time")
    private Timestamp create_time;

}
