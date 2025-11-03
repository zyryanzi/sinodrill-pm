package org.jeecg.modules.sd.entity;

import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecg.common.aspect.annotation.Dict;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: proj
 * @Author: jeecg-boot
 * @Date:   2025-10-12
 * @Version: V1.0
 */
@Data
@TableName("sd_p")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="proj")
public class SdProject implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "id")
    private Integer id;
	/**项目名称*/
	@Excel(name = "项目名称", width = 15)
    @Schema(description = "项目名称")
    private String name;
	/**立项编号*/
	@Excel(name = "立项编号", width = 15)
    @Schema(description = "立项编号")
    private String code;
	/**国家编码*/
	@Excel(name = "国家编码", width = 15)
    @Schema(description = "国家编码")
    private String country;
	/**区域编码*/
	@Excel(name = "区域编码", width = 15)
    @Schema(description = "区域编码")
    private String region;
	/**实施方式：1-自主，2-外协，3-混合*/
	@Excel(name = "实施方式：1-自主，2-外协，3-混合", width = 15)
    @Schema(description = "实施方式：1-自主，2-外协，3-混合")
    private String execType;
	/**钻探类型：0-其他，1-岩芯，2-空反*/
	@Excel(name = "钻探类型：0-其他，1-岩芯，2-空反", width = 15)
    @Schema(description = "钻探类型：0-其他，1-岩芯，2-空反")
    private String drillingType;
	/**计划工作量，单位元*/
	@Excel(name = "计划工作量，单位元", width = 15)
    @Schema(description = "计划工作量，单位元")
    private BigDecimal drillingMeterage;
	/**合同金额，单位元*/
	@Excel(name = "合同金额，单位元", width = 15)
    @Schema(description = "合同金额，单位元")
    private BigDecimal contAmt;
	/**结算金额，单位元*/
	@Excel(name = "结算金额，单位元", width = 15)
    @Schema(description = "结算金额，单位元")
    private BigDecimal settAmt;
	/**开票金额，单位元*/
	@Excel(name = "开票金额，单位元", width = 15)
    @Schema(description = "开票金额，单位元")
    private BigDecimal invAmt;
	/**回款金额，单位元*/
	@Excel(name = "回款金额，单位元", width = 15)
    @Schema(description = "回款金额，单位元")
    private BigDecimal colAmt;
	/**合同起始时间*/
	@Excel(name = "合同起始时间", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "合同起始时间")
    private Date startTime;
	/**合同截止时间*/
	@Excel(name = "合同截止时间", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "合同截止时间")
    private Date endTime;
	/**实际起始时间*/
	@Excel(name = "实际起始时间", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "实际起始时间")
    private Date realStartTime;
	/**实际截止时间*/
	@Excel(name = "实际截止时间", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "实际截止时间")
    private Date realEndTime;
	/**项目负责人*/
	@Excel(name = "项目负责人", width = 15, dictTable = "sys_user", dicText = "realname", dicCode = "username")
	@Dict(dictTable = "sys_user", dicText = "realname", dicCode = "username")
    @Schema(description = "项目负责人")
    private String manager;
	/**负责人联系方式*/
	@Excel(name = "负责人联系方式", width = 15)
    @Schema(description = "负责人联系方式")
    private String managerPhone;
	/**状态：0-未开始，1-进行中，2-进场延误，3-开工延误，4-工期延误，5-项目终止*/
	@Excel(name = "状态：0-未开始，1-进行中，2-进场延误，3-开工延误，4-工期延误，5-项目终止", width = 15)
    @Schema(description = "状态：0-未开始，1-进行中，2-进场延误，3-开工延误，4-工期延误，5-项目终止")
    private String status;
	/**状态：0-未删除，1-已删除*/
	@Excel(name = "状态：0-未删除，1-已删除", width = 15)
    @Schema(description = "状态：0-未删除，1-已删除")
    @TableLogic
    private Integer delFlag;
	/**备注*/
	@Excel(name = "备注", width = 15)
    @Schema(description = "备注")
    private String remark;
	/**更新时间*/
	@Excel(name = "更新时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "更新时间")
    private Date updatedTime;
	/**更新人*/
	@Excel(name = "更新人", width = 15)
    @Schema(description = "更新人")
    private String updatedBy;
}
