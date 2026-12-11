package com.vethospital.backend.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

@Component
public class ApiAccessInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws IOException {

        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String path = request.getRequestURI()
                .substring(request.getContextPath().length());
        String method = request.getMethod();

        if (isPublicEndpoint(path, method)) {
            return true;
        }

        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                    "Please log in first.");
            return false;
        }

        String role = (String) session.getAttribute("userRole");
        if ("ADMIN".equals(role)) {
            return true;
        }

        if ("OWNER".equals(role) && ownerCanAccess(request, path, method, session)) {
            return true;
        }

        if ("DOCTOR".equals(role) && doctorCanAccess(path, method, session)) {
            return true;
        }

        response.sendError(HttpServletResponse.SC_FORBIDDEN,
                "You do not have permission to access this page.");
        return false;
    }

    private boolean isPublicEndpoint(String path, String method) {
        return ("POST".equals(method) && (
                "/api/owners".equals(path)
                || "/api/owners/login".equals(path)
                || "/api/doctors/login".equals(path)
                || "/api/admin/login".equals(path)
                || "/api/admin/setup".equals(path)
        )) || ("POST".equals(method) && "/api/auth/logout".equals(path));
    }

    private boolean ownerCanAccess(
            HttpServletRequest request,
            String path,
            String method,
            HttpSession session) {

        Object ownerId = session.getAttribute("ownerId");
        if (ownerId == null) {
            return false;
        }

        String id = ownerId.toString();
        if ("GET".equals(method) && "/api/doctors".equals(path)) {
            return true;
        }

        if (path.matches("/api/owners/\\d+")) {
            return path.equals("/api/owners/" + id)
                    && ("GET".equals(method) || "PUT".equals(method));
        }

        if (path.matches("/api/animals/owner/\\d+")) {
            return path.equals("/api/animals/owner/" + id)
                    && ("GET".equals(method) || "POST".equals(method));
        }

        if (path.matches("/api/appointments/owner/\\d+")) {
            return path.equals("/api/appointments/owner/" + id)
                    && ("GET".equals(method) || "POST".equals(method));
        }

        if (path.matches("/api/medical-records/owner/\\d+")) {
            return path.equals("/api/medical-records/owner/" + id)
                    && "GET".equals(method);
        }

        return false;
    }

    private boolean doctorCanAccess(
            String path,
            String method,
            HttpSession session) {

        if ("GET".equals(method) && (
                "/api/animals".equals(path)
                || "/api/owners".equals(path)
                || "/api/appointments".equals(path)
                || "/api/medical-records".equals(path)
                || "/api/vaccinations".equals(path)
        )) {
            return true;
        }

        if ("POST".equals(method) && (
                path.matches("/api/medical-records/animal/\\d+")
                || "/api/vaccinations".equals(path)
        )) {
            return true;
        }

        Object doctorId = session.getAttribute("doctorId");
        if (doctorId != null && path.matches("/api/doctors/\\d+")) {
            return path.equals("/api/doctors/" + doctorId)
                    && ("GET".equals(method) || "PUT".equals(method));
        }

        return false;
    }
}
