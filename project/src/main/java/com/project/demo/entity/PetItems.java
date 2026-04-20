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
 * 宠物物品：(PetItems)表实体类
 *
 */
@TableName("`pet_items`")
@Data
@EqualsAndHashCode(callSuper = false)
public class PetItems implements Serializable {

    // PetItems编号
    @TableId(value = "pet_items_id", type = IdType.AUTO)
    private Integer pet_items_id;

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
    // 物品图片
    @TableField(value = "`item_picture`")
    private String item_picture;
    // 物品简介
    @TableField(value = "`item_profile`")
    private String item_profile;



    // 收藏数
    @TableField(value = "collect_len")
    private Integer collect_len;

    // 评论数
    @TableField(value = "comment_len")
    private Integer comment_len;















		// 购买限制次数
	@TableField(value = "item_purchase_limit_times")
	private String item_purchase_limit_times;
	
			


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
