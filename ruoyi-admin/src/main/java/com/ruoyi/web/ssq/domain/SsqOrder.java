package com.ruoyi.web.ssq.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 双色球订单对象 ssq_order
 * 
 * @author ruoyi
 * @date 2025-09-13
 */
public class SsqOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单号 */
    private String id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 投注站ID */
    @Excel(name = "投注站ID")
    private Long stationId;

    /** 期数ID */
    @Excel(name = "期数ID")
    private Long periodId;

    /** 总注数 */
    @Excel(name = "总注数")
    private Long totalBetCount;

    /** 总倍数 */
    @Excel(name = "总倍数")
    private Long totalMultiple;

    /** 订单总金额 */
    @Excel(name = "订单总金额")
    private BigDecimal totalAmount;

    /** 订单状态 */
    @Excel(name = "订单状态")
    private Long status;

    /** 中奖金额 */
    @Excel(name = "中奖金额")
    private BigDecimal winAmount;

    /** 支付时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "支付时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date payTime;

    /** 出票时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "出票时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date ticketTime;

    /** 开奖时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开奖时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date drawTime;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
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
    public void setStationId(Long stationId) 
    {
        this.stationId = stationId;
    }

    public Long getStationId() 
    {
        return stationId;
    }
    public void setPeriodId(Long periodId) 
    {
        this.periodId = periodId;
    }

    public Long getPeriodId() 
    {
        return periodId;
    }
    public void setTotalBetCount(Long totalBetCount) 
    {
        this.totalBetCount = totalBetCount;
    }

    public Long getTotalBetCount() 
    {
        return totalBetCount;
    }
    public void setTotalMultiple(Long totalMultiple) 
    {
        this.totalMultiple = totalMultiple;
    }

    public Long getTotalMultiple() 
    {
        return totalMultiple;
    }
    public void setTotalAmount(BigDecimal totalAmount) 
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() 
    {
        return totalAmount;
    }
    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }
    public void setWinAmount(BigDecimal winAmount) 
    {
        this.winAmount = winAmount;
    }

    public BigDecimal getWinAmount() 
    {
        return winAmount;
    }
    public void setPayTime(Date payTime) 
    {
        this.payTime = payTime;
    }

    public Date getPayTime() 
    {
        return payTime;
    }
    public void setTicketTime(Date ticketTime) 
    {
        this.ticketTime = ticketTime;
    }

    public Date getTicketTime() 
    {
        return ticketTime;
    }
    public void setDrawTime(Date drawTime) 
    {
        this.drawTime = drawTime;
    }

    public Date getDrawTime() 
    {
        return drawTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("stationId", getStationId())
            .append("periodId", getPeriodId())
            .append("totalBetCount", getTotalBetCount())
            .append("totalMultiple", getTotalMultiple())
            .append("totalAmount", getTotalAmount())
            .append("status", getStatus())
            .append("winAmount", getWinAmount())
            .append("payTime", getPayTime())
            .append("ticketTime", getTicketTime())
            .append("drawTime", getDrawTime())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}