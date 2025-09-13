package com.ruoyi.web.ssq.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 双色球期数对象 ssq_period
 * 
 * @author ruoyi
 * @date 2025-09-13
 */
public class SsqPeriod extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 期数ID */
    private Long id;

    /** 期数编码 */
    @Excel(name = "期数编码")
    private String periodCode;

    /** 销售开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "销售开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date startSellTime;

    /** 销售截止时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "销售截止时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endSellTime;

    /** 开奖时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开奖时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date drawTime;

    /** 开奖红球号码 */
    @Excel(name = "开奖红球号码")
    private String redBalls;

    /** 开奖蓝球号码 */
    @Excel(name = "开奖蓝球号码")
    private String blueBall;

    /** 奖池金额 */
    @Excel(name = "奖池金额")
    private BigDecimal prizePool;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setPeriodCode(String periodCode) 
    {
        this.periodCode = periodCode;
    }

    public String getPeriodCode() 
    {
        return periodCode;
    }
    public void setStartSellTime(Date startSellTime) 
    {
        this.startSellTime = startSellTime;
    }

    public Date getStartSellTime() 
    {
        return startSellTime;
    }
    public void setEndSellTime(Date endSellTime) 
    {
        this.endSellTime = endSellTime;
    }

    public Date getEndSellTime() 
    {
        return endSellTime;
    }
    public void setDrawTime(Date drawTime) 
    {
        this.drawTime = drawTime;
    }

    public Date getDrawTime() 
    {
        return drawTime;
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
    public void setPrizePool(BigDecimal prizePool) 
    {
        this.prizePool = prizePool;
    }

    public BigDecimal getPrizePool() 
    {
        return prizePool;
    }
    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("periodCode", getPeriodCode())
            .append("startSellTime", getStartSellTime())
            .append("endSellTime", getEndSellTime())
            .append("drawTime", getDrawTime())
            .append("redBalls", getRedBalls())
            .append("blueBall", getBlueBall())
            .append("prizePool", getPrizePool())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}