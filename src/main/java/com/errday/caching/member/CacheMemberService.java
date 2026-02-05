package com.errday.caching.member;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@Profile("cache")
@RequiredArgsConstructor
public class CacheMemberService implements MemberService{

    private final MemberRepository memberRepository;

    @PostConstruct
    public void init(){
        log.info("init MemberService = CacheMemberService");
    }

    @Override
    @Cacheable(value = "members", key = "#memberId")
    public Member findByMemberId(Long memberId) {
        return memberRepository.findById(memberId).orElseThrow();
    }

    @Override
    @Cacheable(value = "members", key = "#name")
    public Member findByName(String name) {
        return memberRepository.findByName(name).orElseThrow();
    }

    @Override
    @CacheEvict(value="members", key="#memberId")
    public Member save(String name, int age) {
        return memberRepository.save(Member.of(name, age));
    }
}
