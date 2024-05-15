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
import me.zhengjie.modules.database.domain.Crystal;
import me.zhengjie.modules.database.service.CrystalService;
import me.zhengjie.modules.database.domain.vo.CrystalQueryCriteria;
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
@Api(tags = "矿物结构管理")
@RequestMapping("/api/crystal")
public class CrystalController {

    private final CrystalService crystalService;

    @Log("导出数据")
    @ApiOperation("导出数据")
    @GetMapping(value = "/download")
    @PreAuthorize("@el.check('crystal:list')")
    public void exportCrystal(HttpServletResponse response, CrystalQueryCriteria criteria) throws IOException {
        crystalService.download(crystalService.queryAll(criteria), response);
    }

    @GetMapping
    @Log("查询矿物结构")
    @ApiOperation("查询矿物结构")
    @PreAuthorize("@el.check('crystal:list')")
    public ResponseEntity<PageResult<Crystal>> queryCrystal(CrystalQueryCriteria criteria, Page<Object> page){
        return new ResponseEntity<>(crystalService.queryAll(criteria,page),HttpStatus.OK);
    }

    @PostMapping
    @Log("新增矿物结构")
    @ApiOperation("新增矿物结构")
    @PreAuthorize("@el.check('crystal:add')")
    public ResponseEntity<Object> createCrystal(@Validated @RequestBody Crystal resources){
        crystalService.create(resources);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping
    @Log("修改矿物结构")
    @ApiOperation("修改矿物结构")
    @PreAuthorize("@el.check('crystal:edit')")
    public ResponseEntity<Object> updateCrystal(@Validated @RequestBody Crystal resources){
        crystalService.update(resources);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    @Log("删除矿物结构")
    @ApiOperation("删除矿物结构")
    @PreAuthorize("@el.check('crystal:del')")
    public ResponseEntity<Object> deleteCrystal(@RequestBody List<Long> ids) {
        crystalService.deleteAll(ids);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}