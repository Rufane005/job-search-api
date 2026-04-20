package com.example.jobsearchapi.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {

    private final ConcurrentHashMap<String, Long> lastRequestTime = new ConcurrentHashMap<>();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String ip = request.getRemoteAddr();
        long now = System.currentTimeMillis();

        if (lastRequestTime.containsKey(ip) && (now - lastRequestTime.get(ip) < 500)) {
            response.setStatus(429);
            response.getWriter().write("Cox suretli sorgu atirsiniz. Biraz gozleyin.");
            return false;
        }

        lastRequestTime.put(ip, now);
        return true;
    }
}