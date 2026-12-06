package com.example.activityapi.controller;

import com.example.activityapi.common.Result;
import com.example.activityapi.pojo.Admin;
import com.example.activityapi.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/login")
    public ResponseEntity<Result<Admin>> login(@RequestBody Admin admin) {
        Admin loggedIn = adminService.login(admin.getUsername(), admin.getPassword());
        if (loggedIn == null) {
            return ResponseEntity.status(401).body(Result.fail(401, "用户名或密码错误"));
        }
        return ResponseEntity.ok(Result.ok(200, "登录成功", loggedIn));
    }
}