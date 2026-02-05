package com.errday.caching.member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;


    @GetMapping("/{name}")
    public ResponseEntity<Member> getMember(@PathVariable String name) {
        log.info("user name = {}", name);
        return ResponseEntity.ok(memberService.findByName(name));
    }

    @GetMapping("/mock")
    public ResponseEntity<Boolean> mock() {


        for (int i = 0; i < 1000; i++) {
            String name = UUID.randomUUID().toString();
            int age = new Random().nextInt(100);

            memberService.save(name, age);
        }



        return ResponseEntity.ok(true);
    }

}
