package com.example.gateway.filter;
import com.example.gateway.model.ApiKey;
import com.example.gateway.service.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.stereotype.Component;
import java.io.IOException;
@Component
public class GatewayFilter implements Filter {
 private final KeyService keys; private final RateLimitService limiter; private final LogService logs;
 public GatewayFilter(KeyService k,RateLimitService r,LogService l){keys=k;limiter=r;logs=l;}
 public void doFilter(ServletRequest request,ServletResponse response,FilterChain chain)throws IOException,ServletException{
  HttpServletRequest req=(HttpServletRequest)request; HttpServletResponse res=(HttpServletResponse)response;
  String path=req.getRequestURI();
  if(!path.startsWith("/api/public/")){chain.doFilter(request,response);return;}
  long start=System.currentTimeMillis(); ApiKey key=keys.validate(req.getHeader("X-API-Key"));
  if(key==null){res.setStatus(401);res.setContentType("application/json");res.getWriter().write("{\"error\":\"Missing or invalid API key\"}");logs.save(null,path,req.getMethod(),401,System.currentTimeMillis()-start);return;}
  if(!limiter.allow(key.getClientId())){res.setStatus(429);res.setHeader("Retry-After",String.valueOf(limiter.getSeconds()));res.setContentType("application/json");res.getWriter().write("{\"error\":\"Rate limit exceeded\"}");logs.save(key.getClientId(),path,req.getMethod(),429,System.currentTimeMillis()-start);return;}
  try{chain.doFilter(request,response);}finally{logs.save(key.getClientId(),path,req.getMethod(),res.getStatus(),System.currentTimeMillis()-start);}
 }
}
