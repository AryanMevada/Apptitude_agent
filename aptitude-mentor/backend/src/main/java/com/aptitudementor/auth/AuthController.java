package com.aptitudementor.auth;
import com.aptitudementor.common.ApiResponse;import com.aptitudementor.user.UserService;import com.aptitudementor.user.model.User;import lombok.*;import org.springframework.http.ResponseEntity;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/auth") @RequiredArgsConstructor
public class AuthController { private final UserService userService; private final PasswordEncoder encoder; private final JwtUtil jwt;
 @PostMapping("/register") public ResponseEntity<ApiResponse<AuthRes>> register(@RequestBody RegisterReq r){ User u=userService.register(r.email,r.password,r.name); return ResponseEntity.ok(ApiResponse.ok(new AuthRes(jwt.generateToken(u.getEmail())),"Registered")); }
 @PostMapping("/login") public ResponseEntity<ApiResponse<AuthRes>> login(@RequestBody LoginReq r){ User u=userService.findByEmail(r.email); if(!encoder.matches(r.password,u.getPasswordHash())) throw new IllegalArgumentException("Invalid credentials"); return ResponseEntity.ok(ApiResponse.ok(new AuthRes(jwt.generateToken(u.getEmail())),"Logged in")); }
 @PostMapping("/refresh") public ResponseEntity<ApiResponse<AuthRes>> refresh(){ return ResponseEntity.ok(ApiResponse.ok(new AuthRes("implement-refresh"),"Refresh token issued")); }
 @PostMapping("/logout") public ResponseEntity<ApiResponse<String>> logout(){ return ResponseEntity.ok(ApiResponse.ok("ok","Logged out")); }
 @Data static class RegisterReq{String email; String password; String name;} @Data static class LoginReq{String email; String password;} @AllArgsConstructor @Data static class AuthRes{String accessToken;}}
