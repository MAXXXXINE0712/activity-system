package com.example.activityapi.mapper;

import com.example.activityapi.pojo.Registration;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RegistrationMapper {
    @Select("""
            SELECT id, activity_id, name, phone, college, created_at
            FROM registration WHERE activity_id=#{activityId} ORDER BY id
            """)
    List<Registration> findByActivityId(Long activityId);

    @Select("""
            SELECT id, activity_id, name, phone, college, created_at
            FROM registration WHERE activity_id=#{activityId} AND phone=#{phone}
            """)
    Registration findByActivityAndPhone(Long activityId, String phone);

    @Select("SELECT COUNT(*) FROM registration WHERE activity_id=#{activityId}")
    int countByActivityId(Long activityId);

    @Insert("""
            INSERT INTO registration(activity_id, name, phone, college)
            VALUES(#{activityId}, #{name}, #{phone}, #{college})
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Registration registration);
}
