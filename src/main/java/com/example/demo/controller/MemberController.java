package com.example.demo.controller;

import com.example.demo.model.Member;
import com.example.demo.repository.MemberRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
