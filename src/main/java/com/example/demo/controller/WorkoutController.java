package com.example.demo.controller;


import com.example.demo.model.WorkOutLog;
import com.example.demo.repository.MemberRespository;
import com.example.demo.repository.WorkoutLogRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Member;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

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
    public WorkOutLog create(@RequestBody Map<String, Object> payload) {
        Long memberId = Long.valueOf(payload.get("memberId").toString());
        Member member = memberRespository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + memberId));

        WorkOutLog workOutLog = WorkOutLog.builder()
                .member(member)
                .date(LocalDate.parse(payload.get("date").toString()))
                .exerciseName(payload.get("exerciseName").toString())
                .sets(Integer.parseInt(payload.get("sets").toString()))
                .reps(Integer.parseInt(payload.get("reps").toString()))
                .weight(Double.parseDouble(payload.get("weight").toString()))
                .notes(payload.get("notes").toString())
                .build();

        return workoutLogRepository.save(workOutLog);
    }

    @PutMapping("/{id}")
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

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        workoutLogRepository.deleteById(id);
    }

}
