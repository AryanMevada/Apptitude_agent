package com.aptitudementor.session;
import com.aptitudementor.common.ApiResponse;import lombok.RequiredArgsConstructor;import org.springframework.http.ResponseEntity;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/v1/sessions") @RequiredArgsConstructor
public class SessionController { private final SessionService service;
 @PostMapping("/start") public ResponseEntity<ApiResponse<Map<String,Object>>> start(@RequestBody Map<String,Object> req){ return ResponseEntity.ok(ApiResponse.ok(service.startSession(req),"Session started")); }
 @PostMapping("/{id}/submit-answer") public ResponseEntity<ApiResponse<Map<String,Object>>> submit(@PathVariable UUID id,@RequestBody Map<String,Object> req){ return ResponseEntity.ok(ApiResponse.ok(service.submitAnswer(id,req),"Answer submitted")); }
 @PostMapping("/{id}/complete") public ResponseEntity<ApiResponse<Map<String,Object>>> complete(@PathVariable UUID id){ return ResponseEntity.ok(ApiResponse.ok(service.completeSession(id),"Session completed")); }
 @GetMapping("/{id}/summary") public ResponseEntity<ApiResponse<Map<String,Object>>> summary(@PathVariable UUID id){ return ResponseEntity.ok(ApiResponse.ok(Map.of("sessionId",id),"Session summary")); }}