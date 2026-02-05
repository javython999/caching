package com.errday.caching.member;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@Profile("non-cache")
@RequiredArgsConstructor
public class NonCacheMemberService implements MemberService{

    private final MemberRepository memberRepository;

    @PostConstruct
    public void init(){
        log.info("init MemberService = NonCacheMemberService");
    }

    @Override
    public Member findByMemberId(Long memberId) {
        return memberRepository.findById(memberId).orElseThrow();
    }

    @Override
    public Member findByName(String name) {
        return memberRepository.findByName(name).orElseThrow();
    }

    @Override
    public Member save(String name, int age) {
        return memberRepository.save(Member.of(name, age));
    }

}
