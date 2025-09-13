package com.ruoyi.web.lottery3d.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 福彩3D中奖规则对象 lottery_3d_win_rule
 * 
 * @author ruoyi
 * @date 2025-09-13
 */
public class Lottery3dWinRule extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 中奖规则ID */
    private Long id;

    /** 投注类型 */
    @Excel(name = "投注类型")
    private String betType;

    /** 命中条件 */
    @Excel(name = "命中条件")
    private String hitCondition;

    /** 百位命中 */
    @Excel(name = "百位命中")
    private Long hundredHit;

    /** 十位命中 */
    @Excel(name = "十位命中")
    private Long tenHit;

    /** 个位命中 */
    @Excel(name = "个位命中")
    private Long unitHit;

    /** 是否组选 */
    @Excel(name = "是否组选", readConverterExp = "0=-否，1-是")
    private Long isGroup;

    /** 固定奖金 */
    @Excel(name = "固定奖金")
    private BigDecimal fixedAmount;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setBetType(String betType) 
    {
        this.betType = betType;
    }

    public String getBetType() 
    {
        return betType;
    }
    public void setHitCondition(String hitCondition) 
    {
        this.hitCondition = hitCondition;
    }

    public String getHitCondition() 
    {
        return hitCondition;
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
    public void setIsGroup(Long isGroup) 
    {
        this.isGroup = isGroup;
    }

    public Long getIsGroup() 
    {
        return isGroup;
    }
    public void setFixedAmount(BigDecimal fixedAmount) 
    {
        this.fixedAmount = fixedAmount;
    }

    public BigDecimal getFixedAmount() 
    {
        return fixedAmount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("betType", getBetType())
            .append("hitCondition", getHitCondition())
            .append("hundredHit", getHundredHit())
            .append("tenHit", getTenHit())
            .append("unitHit", getUnitHit())
            .append("isGroup", getIsGroup())
            .append("fixedAmount", getFixedAmount())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}