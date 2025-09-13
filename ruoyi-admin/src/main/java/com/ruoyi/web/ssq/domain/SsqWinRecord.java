package com.ruoyi.web.ssq.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 双色球中奖记录对象 ssq_win_record
 * 
 * @author ruoyi
 * @date 2025-09-13
 */
public class SsqWinRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 中奖记录ID */
    private Long id;

    /** 订单ID */
    @Excel(name = "订单ID")
    private String orderId;

    /** 投注ID */
    @Excel(name = "投注ID")
    private Long betId;

    /** 期数ID */
    @Excel(name = "期数ID")
    private Long periodId;

    /** 中奖等级 */
    @Excel(name = "中奖等级")
    private Long winLevel;

    /** 红球命中数 */
    @Excel(name = "红球命中数")
    private Long redHitCount;

    /** 蓝球命中数 */
    @Excel(name = "蓝球命中数")
    private Long blueHitCount;

    /** 单注中奖金额 */
    @Excel(name = "单注中奖金额")
    private BigDecimal singleWinAmount;

    /** 总中奖金额 */
    @Excel(name = "总中奖金额")
    private BigDecimal totalWinAmount;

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
    public void setPeriodId(Long periodId) 
    {
        this.periodId = periodId;
    }

    public Long getPeriodId() 
    {
        return periodId;
    }
    public void setWinLevel(Long winLevel) 
    {
        this.winLevel = winLevel;
    }

    public Long getWinLevel() 
    {
        return winLevel;
    }
    public void setRedHitCount(Long redHitCount) 
    {
        this.redHitCount = redHitCount;
    }

    public Long getRedHitCount() 
    {
        return redHitCount;
    }
    public void setBlueHitCount(Long blueHitCount) 
    {
        this.blueHitCount = blueHitCount;
    }

    public Long getBlueHitCount() 
    {
        return blueHitCount;
    }
    public void setSingleWinAmount(BigDecimal singleWinAmount) 
    {
        this.singleWinAmount = singleWinAmount;
    }

    public BigDecimal getSingleWinAmount() 
    {
        return singleWinAmount;
    }
    public void setTotalWinAmount(BigDecimal totalWinAmount) 
    {
        this.totalWinAmount = totalWinAmount;
    }

    public BigDecimal getTotalWinAmount() 
    {
        return totalWinAmount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("betId", getBetId())
            .append("periodId", getPeriodId())
            .append("winLevel", getWinLevel())
            .append("redHitCount", getRedHitCount())
            .append("blueHitCount", getBlueHitCount())
            .append("singleWinAmount", getSingleWinAmount())
            .append("totalWinAmount", getTotalWinAmount())
            .append("createTime", getCreateTime())
            .toString();
    }
}