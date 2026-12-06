package com.example.activityapi.pojo;

import java.time.LocalDateTime;

public class Checkin {
    private Long id;
    private Long activityId;
    private Long registrationId;
    private String phone;
    private LocalDateTime checkinTime;
    private Long tokenWindow;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getActivityId() { return activityId; }
    public void setActivityId(Long activityId) { this.activityId = activityId; }
    public Long getRegistrationId() { return registrationId; }
    public void setRegistrationId(Long registrationId) { this.registrationId = registrationId; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public LocalDateTime getCheckinTime() { return checkinTime; }
    public void setCheckinTime(LocalDateTime checkinTime) { this.checkinTime = checkinTime; }
    public Long getTokenWindow() { return tokenWindow; }
    public void setTokenWindow(Long tokenWindow) { this.tokenWindow = tokenWindow; }
}