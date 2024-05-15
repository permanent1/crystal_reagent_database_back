/*
*  Copyright 2019-2023 Zheng Jie
*
*  Licensed under the Apache License, Version 2.0 (the "License");
*  you may not use this file except in compliance with the License.
*  You may obtain a copy of the License at
*
*  http://www.apache.org/licenses/LICENSE-2.0
*
*  Unless required by applicable law or agreed to in writing, software
*  distributed under the License is distributed on an "AS IS" BASIS,
*  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
*  See the License for the specific language governing permissions and
*  limitations under the License.
*/
package me.zhengjie.modules.database.rest;

import me.zhengjie.annotation.Log;
import me.zhengjie.modules.database.domain.Reagent;
import me.zhengjie.modules.database.service.ReagentService;
import me.zhengjie.modules.database.domain.vo.ReagentQueryCriteria;
import lombok.RequiredArgsConstructor;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.annotations.*;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import me.zhengjie.utils.PageResult;

/**
* @author DoubleYue
* @date 2024-05-14
**/
@RestController
@RequiredArgsConstructor
@Api(tags = "浮选试剂管理")
@RequestMapping("/api/reagent")
public class ReagentController {

    private final ReagentService reagentService;

    @Log("导出数据")
    @ApiOperation("导出数据")
    @GetMapping(value = "/download")
    @PreAuthorize("@el.check('reagent:list')")
    public void exportReagent(HttpServletResponse response, ReagentQueryCriteria criteria) throws IOException {
        reagentService.download(reagentService.queryAll(criteria), response);
    }

    @GetMapping
    @Log("查询浮选试剂")
    @ApiOperation("查询浮选试剂")
    @PreAuthorize("@el.check('reagent:list')")
    public ResponseEntity<PageResult<Reagent>> queryReagent(ReagentQueryCriteria criteria, Page<Object> page){
        return new ResponseEntity<>(reagentService.queryAll(criteria,page),HttpStatus.OK);
    }

    @PostMapping
    @Log("新增浮选试剂")
    @ApiOperation("新增浮选试剂")
    @PreAuthorize("@el.check('reagent:add')")
    public ResponseEntity<Object> createReagent(@Validated @RequestBody Reagent resources){
        reagentService.create(resources);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping
    @Log("修改浮选试剂")
    @ApiOperation("修改浮选试剂")
    @PreAuthorize("@el.check('reagent:edit')")
    public ResponseEntity<Object> updateReagent(@Validated @RequestBody Reagent resources){
        reagentService.update(resources);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    @Log("删除浮选试剂")
    @ApiOperation("删除浮选试剂")
    @PreAuthorize("@el.check('reagent:del')")
    public ResponseEntity<Object> deleteReagent(@RequestBody List<Long> ids) {
        reagentService.deleteAll(ids);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}