package com.example.gateway.repository;
import com.example.gateway.model.ApiKey;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface ApiKeyRepository extends JpaRepository<ApiKey,Long> {
 Optional<ApiKey> findByKeyHashAndActiveTrue(String keyHash);
}
