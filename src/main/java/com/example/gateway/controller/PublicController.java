package com.example.gateway.controller;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Map;
@RestController @RequestMapping("/api/public")
public class PublicController {
 @GetMapping("/hello") public Map<String,Object> hello(){return Map.of("message","Request passed through the secure API gateway","time",LocalDateTime.now().toString());}
 @GetMapping("/products") public Map<String,Object> products(){return Map.of("products",new String[]{"Laptop","Phone","Keyboard"});}
}
