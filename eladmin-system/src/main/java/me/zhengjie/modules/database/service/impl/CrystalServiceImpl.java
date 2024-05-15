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

import me.zhengjie.modules.database.domain.Crystal;
import me.zhengjie.utils.FileUtil;
import lombok.RequiredArgsConstructor;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import me.zhengjie.modules.database.service.CrystalService;
import me.zhengjie.modules.database.domain.vo.CrystalQueryCriteria;
import me.zhengjie.modules.database.mapper.CrystalMapper;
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
public class CrystalServiceImpl extends ServiceImpl<CrystalMapper, Crystal> implements CrystalService {

    private final CrystalMapper crystalMapper;

    @Override
    public PageResult<Crystal> queryAll(CrystalQueryCriteria criteria, Page<Object> page){
        return PageUtil.toPage(crystalMapper.findAll(criteria, page));
    }

    @Override
    public List<Crystal> queryAll(CrystalQueryCriteria criteria){
        return crystalMapper.findAll(criteria);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void create(Crystal resources) {
        save(resources);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Crystal resources) {
        Crystal crystal = getById(resources.getCrystalId());
        crystal.copy(resources);
        saveOrUpdate(crystal);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAll(List<Long> ids) {
        removeBatchByIds(ids);
    }

    @Override
    public void download(List<Crystal> all, HttpServletResponse response) throws IOException {
        List<Map<String, Object>> list = new ArrayList<>();
        for (Crystal crystal : all) {
            Map<String,Object> map = new LinkedHashMap<>();
            map.put("矿物名称", crystal.getName());
            map.put("矿物种类", crystal.getKindId());
            map.put("矿物中所含元素组成", crystal.getElementComposition());
            map.put("矿物化学式", crystal.getChemicalFormula());
            map.put("矿物晶体结构图", crystal.getCrystalStructure());
            map.put("矿物晶体空间群", crystal.getCrystalSpaceGroup());
            map.put("主要理解面", crystal.getMainCleavagePlane1());
            map.put("主要理解面1侧视图", crystal.getMainCleavagePlane1Sideview());
            map.put("主要理解面1俯视图", crystal.getMainCleavagePlane1Topview());
            map.put("创建日期", crystal.getCreateTime());
            map.put("更新时间", crystal.getUpdateTime());
            map.put("用于计算矿物性质的计算方法", crystal.getCalculationMethod1());
            map.put("电子能级能量", crystal.getElectionEnergyEv1());
            map.put("电荷分布情况", crystal.getChargeDistribution1());
            map.put("能带间隙", crystal.getBandGap1());
            map.put("能带分布情况图", crystal.getEnergyBand1());
            map.put("态密度分布情况图", crystal.getDensityOfState1());
            map.put("用于计算表面性质的计算方法", crystal.getCalculationMethod2());
            map.put("表面原子层数", crystal.getNumberOfAtomicLayers1());
            map.put("表面能量", crystal.getSurfaceEnergyJm21());
            map.put("表面电荷分布情况图", crystal.getChargeDistribution2());
            map.put("表面能带间隙", crystal.getBandGapEv2());
            map.put("表面能带分布情况图", crystal.getEnergyBand2());
            map.put("表面电子态密度分布情况图", crystal.getDensityOfState2());
            list.add(map);
        }
        FileUtil.downloadExcel(list, response);
    }
}