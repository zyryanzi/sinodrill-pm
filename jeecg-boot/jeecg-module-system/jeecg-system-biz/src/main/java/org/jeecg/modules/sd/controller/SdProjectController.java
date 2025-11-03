package org.jeecg.modules.sd.controller;

import java.util.*;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.query.QueryRuleEnum;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecg.common.system.base.controller.JeecgController;
import org.jeecg.modules.sd.entity.SdProject;
import org.jeecg.modules.sd.service.ISdProjectService;
import org.jeecg.modules.sd.service.ISdRFootageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.springframework.security.access.prepost.PreAuthorize;

/**
 * @Description: proj
 * @Author: jeecg-boot
 * @Date: 2025-10-12
 * @Version: V1.0
 */
@Tag(name = "proj")
@RestController
@RequestMapping("/sd/project")
@Slf4j
public class SdProjectController extends JeecgController<SdProject, ISdProjectService> {

    @Autowired
    private ISdProjectService projectService;


    /**
     * 项目下拉字典
     *
     * @param keyword
     * @return
     */
    @Operation(summary = "proj-下拉字典")
    @GetMapping(value = "/dict")
    public Result<List<Map<String, Object>>> getProjDict(@RequestParam(name = "keyword", required = false) String keyword) {
        log.info(">> keyword: {}", keyword);
        List<SdProject> projects = projectService.list(new LambdaQueryWrapper<SdProject>()
                .like(SdProject::getName, keyword));
        List<Map<String, Object>> resp = projects.stream().map(e -> {
            Map<String, Object> map = new HashMap<>();
            map.put("text", e.getName());
            map.put("value", e.getId());
            return map;
        }).toList();
        return Result.OK(resp);
    }

    /**
     * 分页列表查询
     *
     * @param project
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    //@AutoLog(value = "proj-分页列表查询")
    @Operation(summary = "proj-分页列表查询")
    @GetMapping(value = "/list")
    public Result<IPage<SdProject>> queryPageList(SdProject project,
                                                  @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                  @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                  HttpServletRequest req) {


        // 自定义查询规则
        Map<String, QueryRuleEnum> customeRuleMap = new HashMap<>();
        // 自定义多选的查询规则为：LIKE_WITH_OR
        customeRuleMap.put("execType", QueryRuleEnum.LIKE_WITH_OR);
        customeRuleMap.put("drillingType", QueryRuleEnum.LIKE_WITH_OR);
        customeRuleMap.put("status", QueryRuleEnum.LIKE_WITH_OR);
        QueryWrapper<SdProject> queryWrapper = QueryGenerator.initQueryWrapper(project, req.getParameterMap(), customeRuleMap);
        Page<SdProject> page = new Page<SdProject>(pageNo, pageSize);
        IPage<SdProject> pageList = projectService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param project
     * @return
     */
    @AutoLog(value = "proj-添加")
    @Operation(summary = "proj-添加")
    @PreAuthorize("@jps.requiresPermissions('sd:proj:add')")
    @PostMapping(value = "/add")
    public Result<String> add(@RequestBody SdProject project) {
        projectService.save(project);

        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param project
     * @return
     */
    @AutoLog(value = "proj-编辑")
    @Operation(summary = "proj-编辑")
    @PreAuthorize("@jps.requiresPermissions('sd:proj:edit')")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<String> edit(@RequestBody SdProject project) {
        projectService.updateById(project);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "proj-通过id删除")
    @Operation(summary = "proj-通过id删除")
    @PreAuthorize("@jps.requiresPermissions('sd:proj:delete')")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name = "id", required = true) String id) {
        projectService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "proj-批量删除")
    @Operation(summary = "proj-批量删除")
    @PreAuthorize("@jps.requiresPermissions('sd:proj:deleteBatch')")
    @DeleteMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.projectService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功!");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    //@AutoLog(value = "proj-通过id查询")
    @Operation(summary = "proj-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<SdProject> queryById(@RequestParam(name = "id", required = true) String id) {
        SdProject project = projectService.getById(id);
        if (project == null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(project);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param project
     */
    @PreAuthorize("@jps.requiresPermissions('sd:proj:exportXls')")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, SdProject project) {
        return super.exportXls(request, project, SdProject.class, "proj");
    }

    /**
     * 通过excel导入数据
     *
     * @param request
     * @param response
     * @return
     */
    @PreAuthorize("@jps.requiresPermissions('sd:proj:importExcel')")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, SdProject.class);
    }

}
