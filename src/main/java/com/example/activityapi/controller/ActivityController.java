package com.example.activityapi.controller;

import com.example.activityapi.common.Result;
import com.example.activityapi.pojo.Activity;
import com.example.activityapi.service.ActivityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {
    private final ActivityService service;

    public ActivityController(ActivityService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Result<List<Activity>>> list(@RequestParam(required = false) String type,
                                                       @RequestParam(required = false) String status,
                                                       @RequestParam(required = false) String from,
                                                       @RequestParam(required = false) String to) {
        try {
            LocalDateTime fromTime = parse(from);
            LocalDateTime toTime = parse(to);
            return ResponseEntity.ok(Result.ok(200, "查询成功", service.list(type, status, fromTime, toTime)));
        } catch (DateTimeParseException exception) {
            return ResponseEntity.badRequest().body(Result.fail(400, "时间格式应为2026-12-20T19:00:00"));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Result<Activity>> get(@PathVariable Long id) {
        Activity activity = service.get(id);
        if (activity == null) {
            return ResponseEntity.status(404).body(Result.fail(404, "活动不存在"));
        }
        return ResponseEntity.ok(Result.ok(200, "查询成功", activity));
    }

    @PostMapping
    public ResponseEntity<Result<Activity>> create(@RequestBody Activity activity) {
        String message = service.validate(activity);
        if (message != null) {
            return ResponseEntity.badRequest().body(Result.fail(400, message));
        }
        return ResponseEntity.status(201).body(Result.ok(201, "新增成功", service.create(activity)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Result<Activity>> update(@PathVariable Long id, @RequestBody Activity activity) {
        String message = service.validate(activity);
        if (message != null) {
            return ResponseEntity.badRequest().body(Result.fail(400, message));
        }
        Activity updated = service.update(id, activity);
        if (updated == null) {
            return ResponseEntity.status(404).body(Result.fail(404, "活动不存在"));
        }
        return ResponseEntity.ok(Result.ok(200, "修改成功", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Result<Void>> delete(@PathVariable Long id) {
        if (!service.delete(id)) {
            return ResponseEntity.status(404).body(Result.fail(404, "活动不存在"));
        }
        return ResponseEntity.ok(Result.ok(200, "删除成功", null));
    }

    @PostMapping("/{id}/publish")
    public ResponseEntity<Result<Activity>> publish(@PathVariable Long id) {
        if (!service.publish(id)) {
            return ResponseEntity.status(404).body(Result.fail(404, "活动不存在"));
        }
        return ResponseEntity.ok(Result.ok(200, "发布成功", service.get(id)));
    }

    private LocalDateTime parse(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return LocalDateTime.parse(value);
    }

    @PostMapping("/{id}/attachment")
    public ResponseEntity<Result<String>> upload(@PathVariable Long id,
                                                 @RequestParam("file") MultipartFile file) throws IOException {
        if (service.get(id) == null) {
            return ResponseEntity.status(404).body(Result.fail(404, "活动不存在"));
        }
        String filename = file.getOriginalFilename();
        if (filename == null || !filename.toLowerCase().endsWith(".pdf")) {
            return ResponseEntity.badRequest().body(Result.fail(400, "只能上传PDF文件"));
        }
        Path folder = Path.of("uploads");
        Files.createDirectories(folder);
        Path target = folder.resolve("activity-" + id + ".pdf");
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        String url = "/files/activity-" + id + ".pdf";
        service.updateAttachment(id, url);
        return ResponseEntity.ok(Result.ok(200, "附件上传成功", url));
    }
}
