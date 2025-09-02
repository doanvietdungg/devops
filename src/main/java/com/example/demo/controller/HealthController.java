package com.example.demo.controller;

import io.sentry.Sentry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/health")
public class HealthController {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("pong");
    }

    @GetMapping("/check/mysql")
    public ResponseEntity<String> checkMySQL() {
        try {
            log.info("Checking MySQL connection... ");

            throw new RuntimeException("test exception");
//            jdbcTemplate.execute("SELECT 1");
//            return ResponseEntity.ok("MySQL connection OK");
        } catch (Exception e) {
            log.error("Checking MySQL connection... {}", e.getMessage());

            return ResponseEntity.status(500).body("MySQL connection FAILED: " + e.getMessage());
        }
    }

    @GetMapping("/debug-sentry")
    public String testSentry() {
        try {
            throw new RuntimeException("Test Sentry Exception 🚨");
        } catch (Exception e) {
            log.error("Sending test exception to Sentry: {}", e.getMessage());
            io.sentry.Sentry.captureException(e);

        }
        return "Sentry error sent!";
    }

    @GetMapping("/check/mongo")
    public ResponseEntity<String> checkMongo() {
        try {
            boolean hasCollections = mongoTemplate.getCollectionNames().iterator().hasNext();
            return ResponseEntity.ok("MongoDB connection OK");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("MongoDB connection FAILED: " + e.getMessage());
        }
    }

    @GetMapping("/redis/health")
    public ResponseEntity<String> checkRedisConnection() {
        try {
            String pong = redisTemplate.getConnectionFactory().getConnection().ping();
            if ("PONG".equalsIgnoreCase(pong)) {
                return ResponseEntity.ok("Redis is connected");
            } else {
                return ResponseEntity.status(500).body("Redis ping failed");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Redis connection error: " + e.getMessage());
        }
    }
}
