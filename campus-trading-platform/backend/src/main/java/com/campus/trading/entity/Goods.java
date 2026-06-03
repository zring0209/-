package com.campus.trading.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("goods")
public class Goods {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private String images;        // 逗号分隔的图片URL
    private Long categoryId;
    private Long userId;          // 发布者ID
    private Integer condition;    // 成色: 1-全新 2-几乎全新 3-轻微使用 4-明显使用
    private Integer status;       // 0-下架 1-在售 2-已售出
    private Integer viewCount;
    private String campus;        // 校区

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Integer deleted;
}
