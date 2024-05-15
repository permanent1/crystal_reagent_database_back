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
package me.zhengjie.modules.database.service.impl;

import me.zhengjie.modules.database.domain.Reagent;
import me.zhengjie.utils.FileUtil;
import lombok.RequiredArgsConstructor;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import me.zhengjie.modules.database.service.ReagentService;
import me.zhengjie.modules.database.domain.vo.ReagentQueryCriteria;
import me.zhengjie.modules.database.mapper.ReagentMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import me.zhengjie.utils.PageUtil;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import me.zhengjie.utils.PageResult;

/**
* @description 服务实现
* @author DoubleYue
* @date 2024-05-14
**/
@Service
@RequiredArgsConstructor
public class ReagentServiceImpl extends ServiceImpl<ReagentMapper, Reagent> implements ReagentService {

    private final ReagentMapper reagentMapper;

    @Override
    public PageResult<Reagent> queryAll(ReagentQueryCriteria criteria, Page<Object> page){
        return PageUtil.toPage(reagentMapper.findAll(criteria, page));
    }

    @Override
    public List<Reagent> queryAll(ReagentQueryCriteria criteria){
        return reagentMapper.findAll(criteria);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void create(Reagent resources) {
        save(resources);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Reagent resources) {
        Reagent reagent = getById(resources.getReagentId());
        reagent.copy(resources);
        saveOrUpdate(reagent);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAll(List<Long> ids) {
        removeBatchByIds(ids);
    }

    @Override
    public void download(List<Reagent> all, HttpServletResponse response) throws IOException {
        List<Map<String, Object>> list = new ArrayList<>();
        for (Reagent reagent : all) {
            Map<String,Object> map = new LinkedHashMap<>();
            map.put("浮选试剂名称", reagent.getName());
            map.put("浮选矿物类别", reagent.getKindId());
            map.put("浮选药剂使用方法或工艺", reagent.getMethod());
            map.put("真空中能量", reagent.getEnergyVacuum());
            map.put("SMD能量", reagent.getEnergySmd());
            map.put("溶剂自由能", reagent.getSolvationFreeEnergy());
            map.put("最高占据分子轨道的能量（HOMO-1）", reagent.getHomoMinus1());
            map.put("最高占据分子轨道的能量（HOMO）", reagent.getHomo());
            map.put("最低未占据分子轨道的能量（LUMO）", reagent.getLumo());
            map.put("最低未占据分子轨道的能量（LUMO+1）", reagent.getLumoPlus1());
            map.put("HOMO-LUMO能隙", reagent.getHomoLumoGap());
            map.put("零点修正", reagent.getZeroPointCorrection());
            map.put("零点振动能", reagent.getZpve());
            map.put("电离势", reagent.getVea());
            map.put("电子亲和势", reagent.getVip());
            map.put("基本能隙", reagent.getFundamentalGap());
            map.put("偶极矩", reagent.getDipoleMoment());
            map.put("创建日期", reagent.getCreateTime());
            map.put("更新时间", reagent.getUpdateTime());
            list.add(map);
        }
        FileUtil.downloadExcel(list, response);
    }
}