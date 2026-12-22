package com.example.gateway.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="request_logs")
public class RequestLog {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long clientId; private String endpoint; private String method; private int statusCode; private long latencyMs;
 private LocalDateTime createdAt=LocalDateTime.now();
 public RequestLog() {}
 public RequestLog(Long c,String e,String m,int s,long l){clientId=c;endpoint=e;method=m;statusCode=s;latencyMs=l;}
 public Long getId(){return id;} public Long getClientId(){return clientId;} public String getEndpoint(){return endpoint;}
 public String getMethod(){return method;} public int getStatusCode(){return statusCode;} public long getLatencyMs(){return latencyMs;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
