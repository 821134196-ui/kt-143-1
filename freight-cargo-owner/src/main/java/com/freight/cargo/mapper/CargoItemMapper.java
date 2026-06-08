package com.freight.cargo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.freight.cargo.entity.CargoItem;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CargoItemMapper extends BaseMapper<CargoItem> {
}
