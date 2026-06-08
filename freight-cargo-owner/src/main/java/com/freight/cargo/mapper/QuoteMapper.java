package com.freight.cargo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.freight.cargo.entity.Quote;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface QuoteMapper extends BaseMapper<Quote> {
}
