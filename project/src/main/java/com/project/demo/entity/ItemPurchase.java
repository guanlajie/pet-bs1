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
 * 物品购买：(ItemPurchase)表实体类
 *
 */
@TableName("`item_purchase`")
@Data
@EqualsAndHashCode(callSuper = false)
public class ItemPurchase implements Serializable {

    // ItemPurchase编号
    @TableId(value = "item_purchase_id", type = IdType.AUTO)
    private Integer item_purchase_id;

    // 物品名称
    @TableField(value = "`item_name`")
    private String item_name;
    // 物品分类
    @TableField(value = "`item_classification`")
    private String item_classification;
    // 物品规格
    @TableField(value = "`item_specifications`")
    private String item_specifications;
    // 物品价格
    @TableField(value = "`item_price`")
    private Double item_price;
    // 普通用户
    @TableField(value = "`ordinary_user`")
    private Integer ordinary_user;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 购买时间
    @TableField(value = "`purchase_time`")
    private Timestamp purchase_time;
    // 购买数量
    @TableField(value = "`purchase_quantity`")
    private Double purchase_quantity;
    // 购买金额
    @TableField(value = "`purchase_amount`")
    private String purchase_amount;






    // 支付状态
    @TableField(value = "pay_state")
    private String pay_state;

    // 支付类型: 微信、支付宝、网银
    @TableField(value = "pay_type")
    private String pay_type;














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
