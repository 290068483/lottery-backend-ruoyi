package com.ruoyi.web.lottery.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 彩票种类对象 lottery_type
 * 
 * @author ruoyi
 * @date 2025-09-13
 */
public class LotteryType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 彩票种类ID（主键） */
    private Long id;

    /** 彩票名称（如：3D、双色球、大乐透等） */
    @Excel(name = "彩票名称", readConverterExp = "如=：3D、双色球、大乐透等")
    private String name;

    /** 开奖时间规则（如：每周一、三、五开奖） */
    @Excel(name = "开奖时间规则", readConverterExp = "如=：每周一、三、五开奖")
    private String drawTimeRule;

    /** 状态（1-启用，0-停用） */
    @Excel(name = "状态", readConverterExp = "1=-启用，0-停用")
    private Long status;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setDrawTimeRule(String drawTimeRule) 
    {
        this.drawTimeRule = drawTimeRule;
    }

    public String getDrawTimeRule() 
    {
        return drawTimeRule;
    }
    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }
    public void setCreateTime(Date createTime) 
    {
        this.createTime = createTime;
    }

    public Date getCreateTime() 
    {
        return createTime;
    }
    public void setUpdateTime(Date updateTime) 
    {
        this.updateTime = updateTime;
    }

    public Date getUpdateTime() 
    {
        return updateTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("drawTimeRule", getDrawTimeRule())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}