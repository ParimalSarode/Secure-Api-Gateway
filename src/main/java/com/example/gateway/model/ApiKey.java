package com.example.gateway.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="api_keys")
public class ApiKey {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long clientId;
 @Column(unique=true,length=64) private String keyHash;
 private boolean active=true;
 private LocalDateTime createdAt=LocalDateTime.now();
 public ApiKey() {}
 public ApiKey(Long clientId,String keyHash){this.clientId=clientId;this.keyHash=keyHash;}
 public Long getId(){return id;} public Long getClientId(){return clientId;} public boolean isActive(){return active;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setActive(boolean active){this.active=active;}
}
