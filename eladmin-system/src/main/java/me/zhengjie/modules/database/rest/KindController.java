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
import me.zhengjie.modules.database.domain.Kind;
import me.zhengjie.modules.database.domain.vo.KindQueryCriteria;
import me.zhengjie.modules.database.service.KindService;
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
@Api(tags = "类别管理")
@RequestMapping("/api/kind")
public class KindController {

    private final KindService kindService;

    @Log("导出数据")
    @ApiOperation("导出数据")
    @GetMapping(value = "/download")
    @PreAuthorize("@el.check('kind:list')")
    public void exportKind(HttpServletResponse response, KindQueryCriteria criteria) throws IOException {
        kindService.download(kindService.queryAll(criteria), response);
    }

    @ApiOperation("返回全部的类别")
    @GetMapping(value = "/all")
    @PreAuthorize("@el.check('kind:list')")
    public ResponseEntity<List<Kind>> queryAllKind(){
        return new ResponseEntity<>(kindService.queryAll(),HttpStatus.OK);
    }

    @GetMapping
    @Log("查询类别")
    @ApiOperation("查询类别")
    @PreAuthorize("@el.check('kind:list')")
    public ResponseEntity<PageResult<Kind>> queryKind(KindQueryCriteria criteria, Page<Object> page){
        return new ResponseEntity<>(kindService.queryAll(criteria,page),HttpStatus.OK);
    }

    @GetMapping(value="/{id}")
    @Log("根据ID查询类别")
    @ApiOperation("根据ID查询类别")
    @PreAuthorize("@el.check('kind:list')")
    public ResponseEntity<Kind> queryKindById(@PathVariable Long id){
        return new ResponseEntity<>(kindService.findById(id),HttpStatus.OK);
    }

    @PostMapping
    @Log("新增类别")
    @ApiOperation("新增类别")
    @PreAuthorize("@el.check('kind:add')")
    public ResponseEntity<Object> createKind(@Validated @RequestBody Kind resources){
        kindService.create(resources);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping
    @Log("修改类别")
    @ApiOperation("修改类别")
    @PreAuthorize("@el.check('kind:edit')")
    public ResponseEntity<Object> updateKind(@Validated @RequestBody Kind resources){
        kindService.update(resources);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    @Log("删除类别")
    @ApiOperation("删除类别")
    @PreAuthorize("@el.check('kind:del')")
    public ResponseEntity<Object> deleteKind(@RequestBody List<Long> ids) {
        kindService.deleteAll(ids);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}