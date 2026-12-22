package com.example.gateway.model;
import jakarta.persistence.*;
@Entity @Table(name="clients")
public class Client {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String name;
 private boolean active=true;
 public Client() {}
 public Client(String name) { this.name=name; }
 public Long getId(){return id;} public String getName(){return name;} public boolean isActive(){return active;}
 public void setActive(boolean active){this.active=active;}
}
