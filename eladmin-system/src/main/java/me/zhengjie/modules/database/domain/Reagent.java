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
@TableName("db_reagent")
public class Reagent implements Serializable {

    @TableId(value = "reagent_id")
    @ApiModelProperty(value = "ID")
    private Long reagentId;

    @NotBlank
    @ApiModelProperty(value = "浮选试剂名称")
    private String name;

    @NotNull
    @ApiModelProperty(value = "浮选矿物类别")
    private Long kindId;

    @ApiModelProperty(value = "浮选药剂使用方法或工艺")
    private String method;

    @ApiModelProperty(value = "真空中能量")
    private Double energyVacuum;

    @ApiModelProperty(value = "SMD能量")
    private Double energySmd;

    @ApiModelProperty(value = "溶剂自由能")
    private Double solvationFreeEnergy;

    @TableField("homo_minus_1")
    @ApiModelProperty(value = "最高占据分子轨道的能量（HOMO-1）")
    private Double homoMinus1;

    @ApiModelProperty(value = "最高占据分子轨道的能量（HOMO）")
    private Double homo;

    @ApiModelProperty(value = "最低未占据分子轨道的能量（LUMO）")
    private Double lumo;

    @TableField("lumo_plus_1")
    @ApiModelProperty(value = "最低未占据分子轨道的能量（LUMO+1）")
    private Double lumoPlus1;

    @ApiModelProperty(value = "HOMO-LUMO能隙")
    private Double homoLumoGap;

    @ApiModelProperty(value = "零点修正")
    private Double zeroPointCorrection;

    @ApiModelProperty(value = "零点振动能")
    private Double zpve;

    @ApiModelProperty(value = "电离势")
    private Double vea;

    @ApiModelProperty(value = "电子亲和势")
    private Double vip;

    @ApiModelProperty(value = "基本能隙")
    private Double fundamentalGap;

    @ApiModelProperty(value = "偶极矩")
    private Double dipoleMoment;

    @ApiModelProperty(value = "创建日期")
    private Timestamp createTime;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updateTime;

    public void copy(Reagent source){
        BeanUtil.copyProperties(source,this, CopyOptions.create().setIgnoreNullValue(true));
    }
}
