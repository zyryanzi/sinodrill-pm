package org.jeecg.modules.system.entity;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: sd_region
 * @Author: jeecg-boot
 * @Date:   2025-10-14
 * @Version: V1.0
 */
@Data
@TableName("sd_region")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="sd_region")
public class SysRegion implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "id")
    private Integer id;
	/**父级ID（国家的父ID为空）*/
	@Excel(name = "父级ID（国家的父ID为空）", width = 15)
    @Schema(description = "父级ID（国家的父ID为空）")
    private Long parentCode;
	/**地区编码（如行政区划代码或自定义代码）*/
	@Excel(name = "地区编码（如行政区划代码或自定义代码）", width = 15)
    @Schema(description = "地区编码（如行政区划代码或自定义代码）")
    private Long regionCode;
	/**ZIP CODE*/
	@Excel(name = "ZIP CODE", width = 15)
    @Schema(description = "ZIP CODE")
    private Integer zipCode;
	/**城市编码*/
	@Excel(name = "城市编码", width = 15)
    @Schema(description = "城市编码")
    private String cityCode;
	/**地区名称*/
	@Excel(name = "地区名称", width = 15)
    @Schema(description = "地区名称")
    private String name;
	/**短名称*/
	@Excel(name = "短名称", width = 15)
    @Schema(description = "短名称")
    private String shortName;
	/**拼音*/
	@Excel(name = "拼音", width = 15)
    @Schema(description = "拼音")
    private String pinyin;
	/**层级：1-国家，2-省，3-市，4-区县*/
	@Excel(name = "层级：1-国家，2-省，3-市，4-区县", width = 15)
    @Schema(description = "层级：1-国家，2-省，3-市，4-区县")
    private Integer level;
	/**排序号（同级排序）*/
	@Excel(name = "排序号（同级排序）", width = 15)
    @Schema(description = "排序号（同级排序）")
    private Integer sortOrder;
	/**完整名称（如：中国/广东省/广州市/天河区）*/
	@Excel(name = "完整名称（如：中国/广东省/广州市/天河区）", width = 15)
    @Schema(description = "完整名称（如：中国/广东省/广州市/天河区）")
    private String fullName;
	/**备注*/
	@Excel(name = "备注", width = 15)
    @Schema(description = "备注")
    private String remark;
	/**创建人*/
	@Excel(name = "创建人", width = 15)
    @Schema(description = "创建人")
    private String createdBy;
	/**创建时间*/
	@Excel(name = "创建时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间")
    private Date createdTime;
	/**更新人*/
	@Excel(name = "更新人", width = 15)
    @Schema(description = "更新人")
    private String updatedBy;
	/**更新时间*/
	@Excel(name = "更新时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "更新时间")
    private Date updatedTime;
}
