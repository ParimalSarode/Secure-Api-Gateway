package com.example.gateway.repository;
import com.example.gateway.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClientRepository extends JpaRepository<Client,Long> {}
