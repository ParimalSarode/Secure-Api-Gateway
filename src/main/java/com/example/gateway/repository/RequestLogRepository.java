package com.example.gateway.repository;
import com.example.gateway.model.RequestLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface RequestLogRepository extends JpaRepository<RequestLog,Long> {
 List<RequestLog> findTop100ByOrderByCreatedAtDesc();
 long countByStatusCode(int code);
 long countByStatusCodeBetween(int start,int end);
}
