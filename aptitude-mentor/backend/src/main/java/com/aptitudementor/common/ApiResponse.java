package com.aptitudementor.common;
import lombok.*;import java.time.Instant;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class ApiResponse<T>{private boolean success; private T data; private String message; private String timestamp;
 public static <T> ApiResponse<T> ok(T data,String message){ return ApiResponse.<T>builder().success(true).data(data).message(message).timestamp(Instant.now().toString()).build();}}
