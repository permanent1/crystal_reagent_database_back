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
package me.zhengjie.modules.database.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import cn.hutool.core.bean.BeanUtil;
import io.swagger.annotations.ApiModelProperty;
import cn.hutool.core.bean.copier.CopyOptions;
import java.sql.Timestamp;
import java.io.Serializable;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
* @description /
* @author DoubleYue
* @date 2024-05-14
**/
@Data
@TableName("db_crystal")
public class Crystal implements Serializable {

    @TableId(value = "crystal_id", type = IdType.AUTO)
    @ApiModelProperty(value = "ID")
    private Long crystalId;

    @NotBlank
    @ApiModelProperty(value = "矿物名称")
    private String name;

    @NotNull
    @ApiModelProperty(value = "矿物种类")
    private Long kindId;

    @ApiModelProperty(value = "矿物中所含元素组成")
    private String elementComposition;

    @ApiModelProperty(value = "矿物化学式")
    private String chemicalFormula;

    @ApiModelProperty(value = "矿物晶体结构图")
    private String crystalStructure;

    @ApiModelProperty(value = "矿物晶体空间群")
    private String crystalSpaceGroup;

    @TableField("main_cleavage_plane1")
    @ApiModelProperty(value = "主要理解面")
    private String mainCleavagePlane1;

    @TableField("main_cleavage_plane1_sideview")
    @ApiModelProperty(value = "主要理解面1侧视图")
    private String mainCleavagePlane1Sideview;

    @TableField("main_cleavage_plane1_topview")
    @ApiModelProperty(value = "主要理解面1俯视图")
    private String mainCleavagePlane1Topview;

    @ApiModelProperty(value = "创建日期")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    @TableField("calculation_method_1")
    @ApiModelProperty(value = "用于计算矿物性质的计算方法")
    private String calculationMethod1;

    @TableField("election_energy_ev_1")
    @ApiModelProperty(value = "电子能级能量")
    private Double electionEnergyEv1;

    @TableField("charge_distribution_1")
    @ApiModelProperty(value = "电荷分布情况")
    private String chargeDistribution1;

    @TableField("band_gap_1")
    @ApiModelProperty(value = "能带间隙")
    private Double bandGap1;

    @TableField("energy_band_1")
    @ApiModelProperty(value = "能带分布情况图")
    private String energyBand1;

    @TableField("density_of_state_1")
    @ApiModelProperty(value = "态密度分布情况图")
    private String densityOfState1;

    @TableField("calculation_method_2")
    @ApiModelProperty(value = "用于计算表面性质的计算方法")
    private String calculationMethod2;

    @TableField("number_of_atomic_layers_1")
    @ApiModelProperty(value = "表面原子层数")
    private Integer numberOfAtomicLayers1;

    @TableField("surface_energy_jm2_1")
    @ApiModelProperty(value = "表面能量")
    private Double surfaceEnergyJm21;

    @TableField("charge_distribution_2")
    @ApiModelProperty(value = "表面电荷分布情况图")
    private String chargeDistribution2;

    @TableField("band_gap_ev_2")
    @ApiModelProperty(value = "表面能带间隙")
    private Double bandGapEv2;

    @TableField("energy_band_2")
    @ApiModelProperty(value = "表面能带分布情况图")
    private String energyBand2;

    @TableField("density_of_state_2")
    @ApiModelProperty(value = "表面电子态密度分布情况图")
    private String densityOfState2;

    public void copy(Crystal source){
        BeanUtil.copyProperties(source,this, CopyOptions.create().setIgnoreNullValue(true));
    }
}
