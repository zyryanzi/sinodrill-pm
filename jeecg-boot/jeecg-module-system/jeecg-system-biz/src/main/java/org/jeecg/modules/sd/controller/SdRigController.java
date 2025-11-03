package org.jeecg.modules.sd.controller;

import java.util.*;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.query.QueryRuleEnum;
import org.jeecg.modules.sd.entity.SdRig;
import org.jeecg.modules.sd.service.ISdRFootageService;
import org.jeecg.modules.sd.service.ISdRigService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.modules.system.service.ISysDictService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.springframework.security.access.prepost.PreAuthorize;

/**
 * @Description: 钻机信息
 * @Author: jeecg-boot
 * @Date: 2025-10-07
 * @Version: V1.0
 */
@Tag(name = "钻机信息")
@RestController
@RequestMapping("/sd/rig")
@Slf4j
public class SdRigController extends JeecgController<SdRig, ISdRigService> {

    @Autowired
    private ISdRigService rigService;


    @Operation(summary = "钻机-下拉字典")
    @GetMapping(value = "/dict")
    public Result<List<Map<String, String>>> getProjDict(@RequestParam(name = "keyword", required = false) String keyword) {
        log.info(">> keyword: {}", keyword);
        LambdaQueryWrapper<SdRig> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNoneBlank(keyword)) {
            wrapper.like(SdRig::getRigCode, keyword);
        }
        List<SdRig> rigs = rigService.list(wrapper);
        List<Map<String, String>> resp = rigs.stream().map(e -> {
            Map<String, String> map = new HashMap<>();
            map.put("text", e.getRigCode());
            map.put("value", e.getId().toString());
            return map;
        }).collect(Collectors.toList());
        return Result.OK(resp);
    }

    /**
     * 分页列表查询
     *
     * @param rig
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    //@AutoLog(value = "钻机信息-分页列表查询")
    @Operation(summary = "钻机信息-分页列表查询")
    @GetMapping(value = "/list")
    public Result<IPage<SdRig>> queryPageList(SdRig rig,
                                              @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                              @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                              HttpServletRequest req) {


        // 自定义查询规则
        Map<String, QueryRuleEnum> customeRuleMap = new HashMap<>();
        // 自定义多选的查询规则为：LIKE_WITH_OR
        customeRuleMap.put("rigModel", QueryRuleEnum.LIKE_WITH_OR);
        customeRuleMap.put("status", QueryRuleEnum.LIKE_WITH_OR);
        QueryWrapper<SdRig> queryWrapper = QueryGenerator.initQueryWrapper(rig, req.getParameterMap(), customeRuleMap);
        Page<SdRig> page = new Page<SdRig>(pageNo, pageSize);
        IPage<SdRig> pageList = rigService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param rig
     * @return
     */
    @AutoLog(value = "钻机信息-添加")
    @Operation(summary = "钻机信息-添加")
    @PreAuthorize("@jps.requiresPermissions('sd:rig:add')")
    @PostMapping(value = "/add")
    public Result<String> add(@RequestBody SdRig rig) {
        rigService.save(rig);

        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param rig
     * @return
     */
    @AutoLog(value = "钻机信息-编辑")
    @Operation(summary = "钻机信息-编辑")
    @PreAuthorize("@jps.requiresPermissions('sd:rig:edit')")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<String> edit(@RequestBody SdRig rig) {
        rigService.updateById(rig);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "钻机信息-通过id删除")
    @Operation(summary = "钻机信息-通过id删除")
    @PreAuthorize("@jps.requiresPermissions('sd:rig:delete')")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name = "id", required = true) String id) {
        rigService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "钻机信息-批量删除")
    @Operation(summary = "钻机信息-批量删除")
    @PreAuthorize("@jps.requiresPermissions('sd:rig:deleteBatch')")
    @DeleteMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.rigService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功!");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    //@AutoLog(value = "钻机信息-通过id查询")
    @Operation(summary = "钻机信息-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<SdRig> queryById(@RequestParam(name = "id", required = true) String id) {
        SdRig rig = rigService.getById(id);
        if (rig == null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(rig);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param rig
     */
    @PreAuthorize("@jps.requiresPermissions('sd:rig:exportXls')")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, SdRig rig) {
        return super.exportXls(request, rig, SdRig.class, "钻机信息");
    }

    /**
     * 通过excel导入数据
     *
     * @param request
     * @param response
     * @return
     */
    @PreAuthorize("@jps.requiresPermissions('sd:rig:importExcel')")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, SdRig.class);
    }

}
