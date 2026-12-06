package com.example.activityapi.service;

import com.example.activityapi.mapper.RegistrationMapper;
import com.example.activityapi.pojo.Activity;
import com.example.activityapi.pojo.Registration;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistrationService {
    private final RegistrationMapper registrationMapper;
    private final ActivityService activityService;

    public RegistrationService(RegistrationMapper registrationMapper, ActivityService activityService) {
        this.registrationMapper = registrationMapper;
        this.activityService = activityService;
    }

    public List<Registration> list(Long activityId) {
        return registrationMapper.findByActivityId(activityId);
    }

    public String register(Long activityId, Registration registration) {
        Activity activity = activityService.get(activityId);
        if (activity == null || activity.getStatus() == null || activity.getStatus() == 0) {
            return "活动未发布或不存在";
        }
        if (LocalDateTime.now().isAfter(activity.getSignupDeadline())) {
            return "报名已截止";
        }
        if (registration.getName() == null || registration.getName().isBlank()) {
            return "姓名不能为空";
        }
        if (registration.getPhone() == null || !registration.getPhone().matches("\\d{11}")) {
            return "手机号格式不正确";
        }
        if (registration.getCollege() == null || registration.getCollege().isBlank()) {
            return "学院不能为空";
        }
        if (registrationMapper.findByActivityAndPhone(activityId, registration.getPhone()) != null) {
            return "您已报名该活动";
        }
        if (registrationMapper.countByActivityId(activityId) >= activity.getCapacity()) {
            return "报名人数已满";
        }
        registration.setActivityId(activityId);
        registrationMapper.insert(registration);
        return null;
    }
}
