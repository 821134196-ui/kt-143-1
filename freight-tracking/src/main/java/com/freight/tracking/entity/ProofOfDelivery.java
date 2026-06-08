package com.freight.tracking.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.freight.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_proof_of_delivery", autoResultMap = true)
public class ProofOfDelivery extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long waybillId;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> photoUrls;

    private String signatureUrl;

    private String signerName;

    private String signerPhone;

    private LocalDateTime signTime;

    private String remark;
}
