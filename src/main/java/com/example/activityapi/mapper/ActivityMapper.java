package com.example.activityapi.mapper;

import com.example.activityapi.pojo.Activity;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ActivityMapper {
    @Select("""
            SELECT id, title, type, description, location, start_time, end_time,
                   signup_deadline, capacity, live_url, attachment_url, status,
                   published_at, created_at
            FROM activity
            ORDER BY id
            """)
    List<Activity> findAll();

    @Select("""
            SELECT id, title, type, description, location, start_time, end_time,
                   signup_deadline, capacity, live_url, attachment_url, status,
                   published_at, created_at
            FROM activity WHERE id = #{id}
            """)
    Activity findById(Long id);

    @Insert("""
            INSERT INTO activity(title, type, description, location, start_time, end_time,
                                 signup_deadline, capacity, live_url, attachment_url, status)
            VALUES(#{title}, #{type}, #{description}, #{location}, #{startTime}, #{endTime},
                   #{signupDeadline}, #{capacity}, #{liveUrl}, #{attachmentUrl}, 0)
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Activity activity);

    @Update("""
            UPDATE activity
            SET title=#{title}, type=#{type}, description=#{description}, location=#{location},
                start_time=#{startTime}, end_time=#{endTime}, signup_deadline=#{signupDeadline},
                capacity=#{capacity}, live_url=#{liveUrl}
            WHERE id=#{id}
            """)
    int update(Activity activity);

    @Update("UPDATE activity SET status=1, published_at=#{publishedAt} WHERE id=#{id}")
    int publish(Long id, LocalDateTime publishedAt);

    @Update("UPDATE activity SET attachment_url=#{attachmentUrl} WHERE id=#{id}")
    int updateAttachment(@Param("id") Long id, @Param("attachmentUrl") String attachmentUrl);

    @Delete("DELETE FROM activity WHERE id=#{id}")
    int deleteById(Long id);
}
