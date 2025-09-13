package com.ruoyi.web.lottery3d.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 福彩3D开奖结果对象 lottery_3d_draw_result
 * 
 * @author ruoyi
 * @date 2025-09-13
 */
public class Lottery3dDrawResult extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 开奖结果ID */
    private Long id;

    /** 期数ID */
    @Excel(name = "期数ID")
    private Long periodId;

    /** 百位号码 */
    @Excel(name = "百位号码")
    private String hundredDigit;

    /** 十位号码 */
    @Excel(name = "十位号码")
    private String tenDigit;

    /** 个位号码 */
    @Excel(name = "个位号码")
    private String unitDigit;

    /** 开奖时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开奖时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date drawTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setPeriodId(Long periodId) 
    {
        this.periodId = periodId;
    }

    public Long getPeriodId() 
    {
        return periodId;
    }
    public void setHundredDigit(String hundredDigit) 
    {
        this.hundredDigit = hundredDigit;
    }

    public String getHundredDigit() 
    {
        return hundredDigit;
    }
    public void setTenDigit(String tenDigit) 
    {
        this.tenDigit = tenDigit;
    }

    public String getTenDigit() 
    {
        return tenDigit;
    }
    public void setUnitDigit(String unitDigit) 
    {
        this.unitDigit = unitDigit;
    }

    public String getUnitDigit() 
    {
        return unitDigit;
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
            .append("periodId", getPeriodId())
            .append("hundredDigit", getHundredDigit())
            .append("tenDigit", getTenDigit())
            .append("unitDigit", getUnitDigit())
            .append("drawTime", getDrawTime())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}