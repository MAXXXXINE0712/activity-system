package com.example.activityapi.service;

import com.example.activityapi.mapper.ActivityMapper;
import com.example.activityapi.mapper.RegistrationMapper;
import com.example.activityapi.pojo.Activity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActivityService {
    private final ActivityMapper activityMapper;
    private final RegistrationMapper registrationMapper;

    public ActivityService(ActivityMapper activityMapper, RegistrationMapper registrationMapper) {
        this.activityMapper = activityMapper;
        this.registrationMapper = registrationMapper;
    }

    public List<Activity> list(String type, String status, LocalDateTime from, LocalDateTime to) {
        return activityMapper.findAll().stream()
                .filter(activity -> type == null || type.isBlank() || type.equals(activity.getType()))
                .filter(activity -> from == null || !activity.getStartTime().isBefore(from))
                .filter(activity -> to == null || !activity.getStartTime().isAfter(to))
                .peek(this::fill)
                .filter(activity -> status == null || status.isBlank() || status.equals(activity.getDisplayStatus()))
                .toList();
    }

    public Activity get(Long id) {
        Activity activity = activityMapper.findById(id);
        if (activity != null) {
            fill(activity);
        }
        return activity;
    }

    public String validate(Activity activity) {
        if (activity.getTitle() == null || activity.getTitle().isBlank()) {
            return "活动名称不能为空";
        }
        if (activity.getStartTime() == null || activity.getEndTime() == null || activity.getSignupDeadline() == null) {
            return "活动时间不完整";
        }
        if (!activity.getEndTime().isAfter(activity.getStartTime())) {
            return "结束时间必须晚于开始时间";
        }
        if (activity.getSignupDeadline().isAfter(activity.getStartTime())) {
            return "报名截止时间不能晚于活动开始时间";
        }
        if (activity.getCapacity() == null || activity.getCapacity() <= 0) {
            return "人数上限必须大于0";
        }
        return null;
    }

    public Activity create(Activity activity) {
        activityMapper.insert(activity);
        return get(activity.getId());
    }

    public Activity update(Long id, Activity activity) {
        if (activityMapper.findById(id) == null) {
            return null;
        }
        activity.setId(id);
        activityMapper.update(activity);
        return get(id);
    }

    public boolean publish(Long id) {
        if (activityMapper.findById(id) == null) {
            return false;
        }
        activityMapper.publish(id, LocalDateTime.now());
        return true;
    }

    public boolean delete(Long id) {
        return activityMapper.deleteById(id) > 0;
    }

    private void fill(Activity activity) {
        activity.setSignupCount(registrationMapper.countByActivityId(activity.getId()));
        LocalDateTime now = LocalDateTime.now();
        if (activity.getStatus() == null || activity.getStatus() == 0) {
            activity.setDisplayStatus("未发布");
        } else if (now.isAfter(activity.getEndTime())) {
            activity.setDisplayStatus("已结束");
        } else if (now.isAfter(activity.getSignupDeadline())) {
            activity.setDisplayStatus("已截止");
        } else {
            activity.setDisplayStatus("报名中");
        }
    }

    public void updateAttachment(Long id, String attachmentUrl) {
        activityMapper.updateAttachment(id, attachmentUrl);
    }
}
