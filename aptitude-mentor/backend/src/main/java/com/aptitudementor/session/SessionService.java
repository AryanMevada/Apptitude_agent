package com.aptitudementor.session;
import lombok.*;import org.springframework.stereotype.Service;import java.util.*;
@Service public class SessionService {
 public Map<String,Object> startSession(Map<String,Object> req){ return Map.of("sessionId",UUID.randomUUID(),"status","STARTED", "config",req); }
 public Map<String,Object> submitAnswer(UUID sessionId, Map<String,Object> req){ return Map.of("sessionId",sessionId,"accepted",true,"result",req); }
 public Map<String,Object> completeSession(UUID sessionId){ return Map.of("sessionId",sessionId,"status","COMPLETED"); }
}
