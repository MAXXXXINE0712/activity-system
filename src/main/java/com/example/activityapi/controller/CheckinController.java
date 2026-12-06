package com.example.activityapi.controller;

import com.example.activityapi.common.Result;
import com.example.activityapi.pojo.Checkin;
import com.example.activityapi.service.CheckinService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/activities/{activityId}")
public class CheckinController {
    private final CheckinService checkinService;

    public CheckinController(CheckinService checkinService) {
        this.checkinService = checkinService;
    }

    @GetMapping("/checkin-token")
    public Result<Map<String, Object>> token(@PathVariable Long activityId) {
        return Result.ok(200, "查询成功", Map.of(
                "token", checkinService.currentToken(activityId),
                "expiresIn", 30
        ));
    }

    @PostMapping("/checkins")
    public ResponseEntity<Result<Void>> checkin(@PathVariable Long activityId, @RequestBody Map<String, String> body) {
        String message = checkinService.checkin(activityId, body.get("phone"), body.get("token"));
        if (message != null) {
            return ResponseEntity.badRequest().body(Result.fail(400, message));
        }
        return ResponseEntity.ok(Result.ok(200, "签到成功", null));
    }

    @GetMapping("/checkins")
    public Result<List<Checkin>> list(@PathVariable Long activityId) {
        return Result.ok(200, "查询成功", checkinService.list(activityId));
    }
}
