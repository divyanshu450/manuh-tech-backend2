package com.example.demo.repository;

import com.example.demo.model.Member;
import com.example.demo.model.WorkOutLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkoutLogRepository extends JpaRepository<WorkOutLog, Long> {
    List<WorkOutLog> findByMemberIdOrderByDateDesc(Long memberId);
//    List<WorkOutLog> finf();
}
