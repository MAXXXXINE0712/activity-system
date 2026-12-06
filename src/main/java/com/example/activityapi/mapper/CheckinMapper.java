package com.example.activityapi.mapper;

import com.example.activityapi.pojo.Checkin;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CheckinMapper {
    @Select("""
            SELECT id, activity_id, registration_id, phone, checkin_time, token_window
            FROM checkin WHERE activity_id=#{activityId} ORDER BY id
            """)
    List<Checkin> findByActivityId(Long activityId);

    @Select("SELECT COUNT(*) FROM checkin WHERE activity_id=#{activityId} AND phone=#{phone}")
    int countByActivityAndPhone(Long activityId, String phone);

    @Insert("""
            INSERT INTO checkin(activity_id, registration_id, phone, token_window)
            VALUES(#{activityId}, #{registrationId}, #{phone}, #{tokenWindow})
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Checkin checkin);
}
