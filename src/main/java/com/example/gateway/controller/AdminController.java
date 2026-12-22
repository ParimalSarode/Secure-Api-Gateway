package com.example.gateway.controller;
import com.example.gateway.model.Client;
import com.example.gateway.repository.*;
import com.example.gateway.service.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final KeyService keyService; private final ClientRepository clients; private final RequestLogRepository logs; private final RateLimitService limiter;
 @Value("${gateway.admin-key}") private String adminKey;
 public AdminController(KeyService k,ClientRepository c,RequestLogRepository l,RateLimitService r){keyService=k;clients=c;logs=l;limiter=r;}
 private void check(HttpServletRequest r){if(!adminKey.equals(r.getHeader("X-Admin-Key")))throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid admin key");}
 @PostMapping("/clients") public Map<String,Object> create(@RequestBody Map<String,String> body,HttpServletRequest r){
  check(r);String name=body.get("name");if(name==null||name.isBlank())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Client name required");
  String[] data=keyService.create(name);return Map.of("clientId",data[0],"keyId",data[1],"apiKey",data[2],"message","Copy the API key now. It is not shown again.");
 }
 @PostMapping("/keys/{id}/revoke") public Map<String,String> revoke(@PathVariable Long id,HttpServletRequest r){
  check(r);if(!keyService.revoke(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Key not found");return Map.of("message","API key revoked");
 }
 @GetMapping("/clients") public List<Client> clients(HttpServletRequest r){check(r);return clients.findAll();}
 @GetMapping("/logs") public Object logs(HttpServletRequest r){check(r);return logs.findTop100ByOrderByCreatedAtDesc();}
 @GetMapping("/summary") public Map<String,Object> summary(HttpServletRequest r){
  check(r);return Map.of("totalRequests",logs.count(),"successfulRequests",logs.countByStatusCodeBetween(200,299),
   "rejectedRequests",logs.countByStatusCode(401)+logs.countByStatusCode(429),"rateLimitedRequests",logs.countByStatusCode(429),
   "clients",clients.count(),"rateLimit",limiter.getLimit(),"windowSeconds",limiter.getSeconds());
 }
}
