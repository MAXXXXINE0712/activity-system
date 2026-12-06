package com.example.activityapi.controller;

import com.example.activityapi.common.Result;
import com.example.activityapi.pojo.Activity;
import com.example.activityapi.pojo.Registration;
import com.example.activityapi.service.ActivityService;
import com.example.activityapi.service.RegistrationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/activities/{activityId}")
public class RegistrationController {
    private final RegistrationService registrationService;
    private final ActivityService activityService;

    public RegistrationController(RegistrationService registrationService, ActivityService activityService) {
        this.registrationService = registrationService;
        this.activityService = activityService;
    }

    @GetMapping("/poster")
    public ResponseEntity<Result<Map<String, Object>>> poster(@PathVariable Long activityId) {
        Activity activity = activityService.get(activityId);
        if (activity == null) {
            return ResponseEntity.status(404).body(Result.fail(404, "活动不存在"));
        }
        Map<String, Object> poster = new LinkedHashMap<>();
        poster.put("activity", activity);
        poster.put("signupUrl", "http://localhost:8080/api/activities/" + activityId + "/registrations");
        poster.put("signupDeadline", activity.getSignupDeadline());
        poster.put("open", "报名中".equals(activity.getDisplayStatus()));
        return ResponseEntity.ok(Result.ok(200, "查询成功", poster));
    }

    @PostMapping("/registrations")
    public ResponseEntity<Result<Registration>> register(@PathVariable Long activityId,
                                                         @RequestBody Registration registration) {
        String message = registrationService.register(activityId, registration);
        if (message != null) {
            return ResponseEntity.badRequest().body(Result.fail(400, message));
        }
        return ResponseEntity.status(201).body(Result.ok(201, "报名成功", registration));
    }

    @GetMapping("/registrations")
    public Result<List<Registration>> list(@PathVariable Long activityId) {
        return Result.ok(200, "查询成功", registrationService.list(activityId));
    }
}