package com.ruoyi.web.ssq.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 双色球投注对象 ssq_bet
 * 
 * @author ruoyi
 * @date 2025-09-13
 */
public class SsqBet extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 投注ID */
    private Long id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 期数ID */
    @Excel(name = "期数ID")
    private Long periodId;

    /** 红球号码 */
    @Excel(name = "红球号码")
    private String redBalls;

    /** 蓝球号码 */
    @Excel(name = "蓝球号码")
    private String blueBall;

    /** 倍数 */
    @Excel(name = "倍数")
    private Long multiple;

    /** 单注金额 */
    @Excel(name = "单注金额")
    private BigDecimal singleAmount;

    /** 总金额 */
    @Excel(name = "总金额")
    private BigDecimal totalAmount;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }
    public void setPeriodId(Long periodId) 
    {
        this.periodId = periodId;
    }

    public Long getPeriodId() 
    {
        return periodId;
    }
    public void setRedBalls(String redBalls) 
    {
        this.redBalls = redBalls;
    }

    public String getRedBalls() 
    {
        return redBalls;
    }
    public void setBlueBall(String blueBall) 
    {
        this.blueBall = blueBall;
    }

    public String getBlueBall() 
    {
        return blueBall;
    }
    public void setMultiple(Long multiple) 
    {
        this.multiple = multiple;
    }

    public Long getMultiple() 
    {
        return multiple;
    }
    public void setSingleAmount(BigDecimal singleAmount) 
    {
        this.singleAmount = singleAmount;
    }

    public BigDecimal getSingleAmount() 
    {
        return singleAmount;
    }
    public void setTotalAmount(BigDecimal totalAmount) 
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() 
    {
        return totalAmount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("periodId", getPeriodId())
            .append("redBalls", getRedBalls())
            .append("blueBall", getBlueBall())
            .append("multiple", getMultiple())
            .append("singleAmount", getSingleAmount())
            .append("totalAmount", getTotalAmount())
            .append("createTime", getCreateTime())
            .toString();
    }
}