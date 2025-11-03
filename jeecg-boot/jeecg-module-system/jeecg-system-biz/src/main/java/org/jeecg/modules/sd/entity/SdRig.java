package org.jeecg.modules.sd.entity;

import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 钻机信息表
 * @Author: jeecg-boot
 * @Date:   2025-10-07
 * @Version: V1.0
 */
@Data
@TableName("sd_r")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="钻机信息表")
public class SdRig implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "id")
    private java.lang.Integer id;
	/**钻机编号*/
	@Excel(name = "钻机编号", width = 15)
    @Schema(description = "钻机编号")
    private java.lang.String rigCode;
	/**钻机型号*/
	@Excel(name = "钻机型号", width = 15)
    @Schema(description = "钻机型号")
    private java.lang.String rigModel;
	/**采购时间*/
	@Excel(name = "采购时间", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "采购时间")
    private java.util.Date purDate;
	/**采购金额*/
	@Excel(name = "采购金额", width = 15)
    @Schema(description = "采购金额")
    private java.math.BigDecimal purAmt;
	/**类型：1-传统立轴，2-全液压，3-空反，4-便携式*/
	@Excel(name = "类型：1-传统立轴，2-全液压，3-空反，4-便携式", width = 15)
    @Schema(description = "类型：1-传统立轴，2-全液压，3-空反，4-便携式")
    private java.lang.String type;
	/**产地：1-国产，2-合资，3-进口*/
	@Excel(name = "产地：1-国产，2-合资，3-进口", width = 15)
    @Schema(description = "产地：1-国产，2-合资，3-进口")
    private java.lang.String area;
	/**状态：0-新机，1-生产中，2-入库，3-报废*/
	@Excel(name = "状态：0-新机，1-生产中，2-入库，3-报废", width = 15)
    @Schema(description = "状态：0-新机，1-生产中，2-入库，3-报废")
    private java.lang.String status;
	/**状态：0-未删除，1-已删除*/
	@Excel(name = "状态：0-未删除，1-已删除", width = 15)
    @Schema(description = "状态：0-未删除，1-已删除")
    @TableLogic
    private java.lang.Integer delFlag;
	/**备注*/
	@Excel(name = "备注", width = 15)
    @Schema(description = "备注")
    private java.lang.String remark;
	/**创建时间*/
	@Excel(name = "创建时间", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "创建时间")
    private java.util.Date createdTime;
	/**更新时间*/
	@Excel(name = "更新时间", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "更新时间")
    private java.util.Date updatedTime;
	/**创建人*/
	@Excel(name = "创建人", width = 15)
    @Schema(description = "创建人")
    private java.lang.String createdBy;
	/**更新人*/
	@Excel(name = "更新人", width = 15)
    @Schema(description = "更新人")
    private java.lang.String updatedBy;
}
