package com.example.demo.controller;

import com.example.demo.model.Member;
import com.example.demo.repository.MemberRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

        private final MemberRespository memberRespository;
        @GetMapping
        public List<Member> getAllMembers() {
            return memberRespository.findAll();
        }

        @PostMapping
        public Member addMember(@RequestBody Member member) {
            // Set the bidirectional relationship
            if (member.getWorkOutLogs() != null) {
                member.getWorkOutLogs().forEach(workOutLog -> workOutLog.setMember(member));
            }
            return memberRespository.save(member);
        }
}
