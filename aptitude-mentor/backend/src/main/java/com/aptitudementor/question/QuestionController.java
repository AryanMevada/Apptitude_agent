package com.aptitudementor.question;
import com.aptitudementor.common.ApiResponse;import com.aptitudementor.question.model.Question;import lombok.RequiredArgsConstructor;import org.springframework.http.ResponseEntity;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/v1/questions") @RequiredArgsConstructor
public class QuestionController { private final QuestionRepository repo;
 @GetMapping public ResponseEntity<ApiResponse<List<Question>>> all(){ return ResponseEntity.ok(ApiResponse.ok(repo.findAll(),"Questions fetched")); }
 @GetMapping("/{id}") public ResponseEntity<ApiResponse<Question>> one(@PathVariable UUID id){ return ResponseEntity.ok(ApiResponse.ok(repo.findById(id).orElseThrow(),"Question fetched")); }
 @PostMapping public ResponseEntity<ApiResponse<Question>> create(@RequestBody Question q){ return ResponseEntity.ok(ApiResponse.ok(repo.save(q),"Question created")); }
 @PutMapping("/{id}") public ResponseEntity<ApiResponse<Question>> update(@PathVariable UUID id,@RequestBody Question q){ q.setId(id); return ResponseEntity.ok(ApiResponse.ok(repo.save(q),"Question updated")); }
 @DeleteMapping("/{id}") public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id){ repo.deleteById(id); return ResponseEntity.ok(ApiResponse.ok("deleted","Question deleted")); }}