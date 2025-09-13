package com.ruoyi.web.lottery3d.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 福彩3D中奖记录对象 lottery_3d_win_record
 * 
 * @author ruoyi
 * @date 2025-09-13
 */
public class Lottery3dWinRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 中奖记录ID */
    private Long id;

    /** 订单ID */
    @Excel(name = "订单ID")
    private String orderId;

    /** 选号ID */
    @Excel(name = "选号ID")
    private Long selectionId;

    /** 期数ID */
    @Excel(name = "期数ID")
    private Long periodId;

    /** 投注类型 */
    @Excel(name = "投注类型")
    private String betType;

    /** 百位命中 */
    @Excel(name = "百位命中")
    private Long hundredHit;

    /** 十位命中 */
    @Excel(name = "十位命中")
    private Long tenHit;

    /** 个位命中 */
    @Excel(name = "个位命中")
    private Long unitHit;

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
    public void setSelectionId(Long selectionId) 
    {
        this.selectionId = selectionId;
    }

    public Long getSelectionId() 
    {
        return selectionId;
    }
    public void setPeriodId(Long periodId) 
    {
        this.periodId = periodId;
    }

    public Long getPeriodId() 
    {
        return periodId;
    }
    public void setBetType(String betType) 
    {
        this.betType = betType;
    }

    public String getBetType() 
    {
        return betType;
    }
    public void setHundredHit(Long hundredHit) 
    {
        this.hundredHit = hundredHit;
    }

    public Long getHundredHit() 
    {
        return hundredHit;
    }
    public void setTenHit(Long tenHit) 
    {
        this.tenHit = tenHit;
    }

    public Long getTenHit() 
    {
        return tenHit;
    }
    public void setUnitHit(Long unitHit) 
    {
        this.unitHit = unitHit;
    }

    public Long getUnitHit() 
    {
        return unitHit;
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
            .append("selectionId", getSelectionId())
            .append("periodId", getPeriodId())
            .append("betType", getBetType())
            .append("hundredHit", getHundredHit())
            .append("tenHit", getTenHit())
            .append("unitHit", getUnitHit())
            .append("singleWinAmount", getSingleWinAmount())
            .append("totalWinAmount", getTotalWinAmount())
            .append("createTime", getCreateTime())
            .toString();
    }
}