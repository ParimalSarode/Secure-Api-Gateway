package com.example.gateway.service;
import com.example.gateway.model.RequestLog;
import com.example.gateway.repository.RequestLogRepository;
import org.springframework.stereotype.Service;
@Service
public class LogService {
 private final RequestLogRepository logs;
 public LogService(RequestLogRepository l){logs=l;}
 public void save(Long id,String path,String method,int status,long ms){logs.save(new RequestLog(id,path,method,status,ms));}
}
