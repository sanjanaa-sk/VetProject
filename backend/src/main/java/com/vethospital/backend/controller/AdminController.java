package com.vethospital.backend.controller;

import com.vethospital.backend.entity.Admin;
import com.vethospital.backend.service.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/setup")
    public Map<String, Object> setupFirstAdmin(
            @RequestBody Map<String, String> data,
            HttpSession session) {

        Admin admin = adminService.setupFirstAdmin(
                data.get("email"),
                data.get("password")
        );

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Admin account created.");
        response.put("adminId", admin.getId());
        session.setAttribute("userRole", "ADMIN");
        session.setAttribute("adminId", admin.getId());
        return response;
    }

    @PostMapping("/login")
    public Map<String, Object> login(
            @RequestBody Map<String, String> data,
            HttpSession session) {

        String email = data.get("email");
        String password = data.get("password");
        boolean success = adminService.verifyLogin(email, password);

        Map<String, Object> response = new HashMap<>();
        response.put("success", success);

        if (success) {
            session.setAttribute("userRole", "ADMIN");
            response.put("message", "Login successful.");
        } else {
            response.put("message", "Invalid email or password.");
        }

        return response;
    }

    @PostMapping("/logout")
    public Map<String, Object> logout(HttpSession session) {
        session.invalidate();
        return Map.of("success", true, "message", "Logged out.");
    }
}
