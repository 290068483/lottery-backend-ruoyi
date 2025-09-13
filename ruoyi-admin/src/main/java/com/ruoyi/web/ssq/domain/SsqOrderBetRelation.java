package com.ruoyi.web.ssq.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 双色球订单投注关联对象 ssq_order_bet_relation
 * 
 * @author ruoyi
 * @date 2025-09-13
 */
public class SsqOrderBetRelation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 关联ID（主键） */
    private Long id;

    /** 订单ID（关联ssq_order表） */
    @Excel(name = "订单ID", readConverterExp = "关=联ssq_order表")
    private String orderId;

    /** 投注ID（关联ssq_bet表） */
    @Excel(name = "投注ID", readConverterExp = "关=联ssq_bet表")
    private Long betId;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setOrderId(String orderId) 
    {
        this.orderId = orderId;
    }

    public String getOrderId() 
    {
        return orderId;
    }
    public void setBetId(Long betId) 
    {
        this.betId = betId;
    }

    public Long getBetId() 
    {
        return betId;
    }
    public void setCreateTime(Date createTime) 
    {
        this.createTime = createTime;
    }

    public Date getCreateTime() 
    {
        return createTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("betId", getBetId())
            .append("createTime", getCreateTime())
            .toString();
    }
}