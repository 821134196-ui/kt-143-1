package com.freight.tracking.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.freight.tracking.entity.GpsTrack;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface GpsTrackMapper extends BaseMapper<GpsTrack> {

    @Select("SELECT * FROM t_gps_track WHERE waybill_id = #{waybillId} AND timestamp >= #{startTime} AND timestamp <= #{endTime} AND deleted = 0 ORDER BY timestamp ASC")
    List<GpsTrack> selectByWaybillAndTimeRange(@Param("waybillId") Long waybillId,
                                               @Param("startTime") LocalDateTime startTime,
                                               @Param("endTime") LocalDateTime endTime);
}
