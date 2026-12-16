package com.thiago.knnchatbotapi.config;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private static final String CHAT_PATH = "/api/v1/messages";
    private static final int MAX_BUCKETS = 10_000;
    private static final long CLEANUP_INTERVAL_MILLIS = Duration.ofMinutes(5).toMillis();

    private final Map<String, BucketEntry> buckets = new ConcurrentHashMap<>();
    private volatile long lastCleanup = System.currentTimeMillis();

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        if (!"POST".equalsIgnoreCase(request.getMethod())
                || !CHAT_PATH.equals(request.getRequestURI())) {
            filterChain.doFilter(request, response);
            return;
        }

        cleanupIfNeeded();
        String ip = request.getRemoteAddr();
        BucketEntry entry = buckets.computeIfAbsent(ip, ignored -> new BucketEntry(newBucket()));

        if (entry.bucket().tryConsume(1)) {
            entry.touch();
            filterChain.doFilter(request, response);
            return;
        }

        response.setStatus(429);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Retry-After", "6");
        response.getWriter().write("""
                {"error":"rate_limit_exceeded","message":"Muitas mensagens em pouco tempo. Tente novamente em alguns segundos."}
                """);
    }

    private Bucket newBucket() {
        Bandwidth limit = Bandwidth.builder()
                .capacity(10)
                .refillGreedy(10, Duration.ofMinutes(1))
                .build();

        return Bucket.builder().addLimit(limit).build();
    }

    private void cleanupIfNeeded() {
        long now = System.currentTimeMillis();
        if (now - lastCleanup < CLEANUP_INTERVAL_MILLIS) {
            return;
        }
        synchronized (this) {
            if (now - lastCleanup < CLEANUP_INTERVAL_MILLIS) {
                return;
            }
            buckets.entrySet().removeIf(entry -> now - entry.getValue().lastAccess() > CLEANUP_INTERVAL_MILLIS);
            if (buckets.size() > MAX_BUCKETS) {
                buckets.clear();
            }
            lastCleanup = now;
        }
    }

    private static final class BucketEntry {
        private final Bucket bucket;
        private volatile long lastAccess = System.currentTimeMillis();

        private BucketEntry(Bucket bucket) {
            this.bucket = bucket;
        }

        private Bucket bucket() {
            return bucket;
        }

        private long lastAccess() {
            return lastAccess;
        }

        private void touch() {
            lastAccess = System.currentTimeMillis();
        }
    }
}
