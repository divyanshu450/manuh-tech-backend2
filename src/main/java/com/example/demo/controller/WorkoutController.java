package com.example.demo.controller;


import com.example.demo.model.Member;
import com.example.demo.model.WorkOutLog;
import com.example.demo.repository.MemberRespository;
import com.example.demo.repository.WorkoutLogRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workouts")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutLogRepository workoutLogRepository;
    private final MemberRespository memberRespository;

    @GetMapping
    public List<WorkOutLog> getByMember(@RequestParam Long memberId) {
        return workoutLogRepository.findByMemberIdOrderByDateDesc(memberId);
    }

    @GetMapping("/{id}")
    public WorkOutLog getOne(@PathVariable Long id) {
        return workoutLogRepository.findById(id).orElseThrow(() -> new RuntimeException("Workout log not found"));
    }

    @PostMapping
    public WorkOutLog create(@Valid @RequestBody WorkOutLog workOutLog) {
        Member member = memberRespository.findById(workOutLog.getMember().getId()).orElseThrow(() -> new RuntimeException("Member not found"));
        workOutLog.setMember(member);
        return workoutLogRepository.save(workOutLog);
    }
    @PutMapping
    public WorkOutLog update(@PathVariable Long id, @Valid @RequestBody WorkOutLog workOutLog) {
        WorkOutLog existing = workoutLogRepository.findById(id).orElseThrow(() -> new RuntimeException("Member not found"));
        existing.setNotes(workOutLog.getNotes());
        existing.setDate(workOutLog.getDate());
        existing.setSets(workOutLog.getSets());
        existing.setReps(workOutLog.getReps());
        existing.setWeight(workOutLog.getWeight());
        existing.setExerciseName(workOutLog.getExerciseName());
        return workoutLogRepository.save(existing);
    }

    @DeleteMapping
    public void delete(@PathVariable Long id) {
        workoutLogRepository.deleteById(id);
    }

}
