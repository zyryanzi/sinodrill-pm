package org.jeecg.modules.system.controller;

import java.util.Arrays;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.system.entity.SysRegion;
import org.jeecg.modules.system.service.ISysRegionService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.springframework.security.access.prepost.PreAuthorize;
 /**
 * @Description: 国家地区
 * @Author: jeecg-boot
 * @Date:   2025-10-14
 * @Version: V1.0
 */
@Tag(name="国家地区")
@RestController
@RequestMapping("/sys/region")
@Slf4j
public class SysRegionController extends JeecgController<SysRegion, ISysRegionService> {
	@Autowired
	private ISysRegionService regionService;
	
	/**
	 * 分页列表查询
	 *
	 * @param region
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "国家地区-分页列表查询")
	@Operation(summary="国家地区-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<SysRegion>> queryPageList(SysRegion region,
												  @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
												  @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
												  HttpServletRequest req) {


        QueryWrapper<SysRegion> queryWrapper = QueryGenerator.initQueryWrapper(region, req.getParameterMap());
		Page<SysRegion> page = new Page<SysRegion>(pageNo, pageSize);
		IPage<SysRegion> pageList = regionService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param region
	 * @return
	 */
	@AutoLog(value = "国家地区-添加")
	@Operation(summary="国家地区-添加")
	@PreAuthorize("@jps.requiresPermissions('system:region:add')")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody SysRegion region) {
		regionService.save(region);

		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param region
	 * @return
	 */
	@AutoLog(value = "国家地区-编辑")
	@Operation(summary="国家地区-编辑")
    @PreAuthorize("@jps.requiresPermissions('system:region:edit')")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody SysRegion region) {
		regionService.updateById(region);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "国家地区-通过id删除")
	@Operation(summary="国家地区-通过id删除")
    @PreAuthorize("@jps.requiresPermissions('system:region:delete')")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		regionService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "国家地区-批量删除")
	@Operation(summary="国家地区-批量删除")
    @PreAuthorize("@jps.requiresPermissions('system:region:deleteBatch')")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.regionService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "国家地区-通过id查询")
	@Operation(summary="国家地区-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<SysRegion> queryById(@RequestParam(name="id",required=true) String id) {
		SysRegion region = regionService.getById(id);
		if(region==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(region);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param region
    */
    @PreAuthorize("@jps.requiresPermissions('system:region:exportXls')")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, SysRegion region) {
        return super.exportXls(request, region, SysRegion.class, "国家地区");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @PreAuthorize("@jps.requiresPermissions('system:region:importExcel')")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, SysRegion.class);
    }

}
