package com.example.activityapi.service;

import com.example.activityapi.mapper.AdminMapper;
import com.example.activityapi.pojo.Admin;
import org.springframework.stereotype.Service;

@Service
public class AdminService {
    private final AdminMapper adminMapper;

    public AdminService(AdminMapper adminMapper) {
        this.adminMapper = adminMapper;
    }

    public Admin login(String username, String password) {
        Admin admin = adminMapper.findByUsername(username);
        if (admin == null || !admin.getPassword().equals(password)) {
            return null;
        }
        admin.setPassword(null);
        return admin;
    }
}