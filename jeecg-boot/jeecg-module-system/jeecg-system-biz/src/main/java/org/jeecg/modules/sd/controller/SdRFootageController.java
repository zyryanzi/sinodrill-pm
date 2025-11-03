package org.jeecg.modules.sd.controller;

import java.util.*;
import java.util.stream.Collectors;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.query.QueryRuleEnum;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.sd.entity.SdRFootage;
import org.jeecg.modules.sd.service.ISdRFootageService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import com.alibaba.fastjson.JSON;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.springframework.security.access.prepost.PreAuthorize;

/**
 * @Description: 进尺表
 * @Author: jeecg-boot
 * @Date: 2025-10-16
 * @Version: V1.0
 */
@Tag(name = "进尺表")
@RestController
@RequestMapping("/sd/sdRFootage")
@Slf4j
public class SdRFootageController extends JeecgController<SdRFootage, ISdRFootageService> {
    @Autowired
    private ISdRFootageService sdRFootageService;
    @Autowired
    private ISdRFootageService rFootageService;


    @Operation(summary = "钻孔-下拉字典")
    @GetMapping(value = "/hole/dict")
    public Result<List<Map<String, String>>> getHoleDict(@RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                         @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                         @RequestParam(name = "projId", required = false) Long projId,
                                                         @RequestParam(name = "rigId", required = false) Long rigId) {
        Page<SdRFootage> page = new Page<>(pageNo, pageSize);
        Page<SdRFootage> footagePage = rFootageService.listHoleName(page, projId, rigId);

        if (footagePage.getTotal() == 0) {
            return Result.OK(Collections.emptyList());
        }

        List<Map<String, String>> resp = footagePage.getRecords().stream()
                .map(e -> {
                    Map<String, String> map = new HashMap<>();
                    String holeName = e.getProjId() + "-" + e.getRigId() + "-" + e.getHoleNo();
                    map.put("text", holeName);
                    map.put("value", holeName);
                    return map;
                }).toList();
        return Result.OK(resp);
    }

    /**
     * 分页列表查询
     *
     * @param sdRFootage
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    //@AutoLog(value = "进尺表-分页列表查询")
    @Operation(summary = "进尺表-分页列表查询")
    @GetMapping(value = "/list")
    public Result<IPage<SdRFootage>> queryPageList(SdRFootage sdRFootage,
                                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                   HttpServletRequest req) {


        QueryWrapper<SdRFootage> queryWrapper = QueryGenerator.initQueryWrapper(sdRFootage, req.getParameterMap());
        Page<SdRFootage> page = new Page<SdRFootage>(pageNo, pageSize);
        IPage<SdRFootage> pageList = sdRFootageService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param sdRFootage
     * @return
     */
    @AutoLog(value = "进尺表-添加")
    @Operation(summary = "进尺表-添加")
    @PreAuthorize("@jps.requiresPermissions('sd:r_footage:add')")
    @PostMapping(value = "/add")
    public Result<String> add(@RequestBody SdRFootage sdRFootage) {
        sdRFootageService.save(sdRFootage);

        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param sdRFootage
     * @return
     */
    @AutoLog(value = "进尺表-编辑")
    @Operation(summary = "进尺表-编辑")
    @PreAuthorize("@jps.requiresPermissions('sd:r_footage:edit')")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<String> edit(@RequestBody SdRFootage sdRFootage) {
        sdRFootageService.updateById(sdRFootage);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "进尺表-通过id删除")
    @Operation(summary = "进尺表-通过id删除")
    @PreAuthorize("@jps.requiresPermissions('sd:r_footage:delete')")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name = "id", required = true) String id) {
        sdRFootageService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "进尺表-批量删除")
    @Operation(summary = "进尺表-批量删除")
    @PreAuthorize("@jps.requiresPermissions('sd:r_footage:deleteBatch')")
    @DeleteMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.sdRFootageService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功!");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    //@AutoLog(value = "进尺表-通过id查询")
    @Operation(summary = "进尺表-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<SdRFootage> queryById(@RequestParam(name = "id", required = true) String id) {
        SdRFootage sdRFootage = sdRFootageService.getById(id);
        if (sdRFootage == null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(sdRFootage);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param sdRFootage
     */
    @PreAuthorize("@jps.requiresPermissions('sd:r_footage:exportXls')")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, SdRFootage sdRFootage) {
        return super.exportXls(request, sdRFootage, SdRFootage.class, "进尺表");
    }

    /**
     * 通过excel导入数据
     *
     * @param request
     * @param response
     * @return
     */
    @PreAuthorize("@jps.requiresPermissions('sd:r_footage:importExcel')")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, SdRFootage.class);
    }

}
