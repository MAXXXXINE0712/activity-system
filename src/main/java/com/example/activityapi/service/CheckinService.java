package com.example.activityapi.service;

import com.example.activityapi.mapper.CheckinMapper;
import com.example.activityapi.pojo.Checkin;
import com.example.activityapi.pojo.Registration;
import com.example.activityapi.mapper.RegistrationMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class CheckinService {
    private final CheckinMapper checkinMapper;
    private final RegistrationMapper registrationMapper;

    public CheckinService(CheckinMapper checkinMapper, RegistrationMapper registrationMapper) {
        this.checkinMapper = checkinMapper;
        this.registrationMapper = registrationMapper;
    }

    public List<Checkin> list(Long activityId) {
        return checkinMapper.findByActivityId(activityId);
    }

    public String currentToken(Long activityId) {
        return token(activityId, window());
    }

    public String checkin(Long activityId, String phone, String token) {
        long now = window();
        if (!token(activityId, now).equals(token) && !token(activityId, now - 1).equals(token)) {
            return "签到码无效或已过期";
        }
        Registration registration = registrationMapper.findByActivityAndPhone(activityId, phone);
        if (registration == null) {
            return "未查询到报名记录";
        }
        if (checkinMapper.countByActivityAndPhone(activityId, phone) > 0) {
            return "您已签到";
        }
        Checkin checkin = new Checkin();
        checkin.setActivityId(activityId);
        checkin.setRegistrationId(registration.getId());
        checkin.setPhone(phone);
        checkin.setTokenWindow(now);
        checkinMapper.insert(checkin);
        return null;
    }

    private long window() {
        return Instant.now().getEpochSecond() / 30;
    }

    private String token(Long activityId, long window) {
        return Integer.toHexString((activityId + ":" + window + ":activity-checkin").hashCode());
    }
}
