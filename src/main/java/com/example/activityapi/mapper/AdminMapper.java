package com.example.activityapi.mapper;

import com.example.activityapi.pojo.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AdminMapper {
    @Select("SELECT id, username, password, name FROM admin WHERE username=#{username}")
    Admin findByUsername(String username);
}
