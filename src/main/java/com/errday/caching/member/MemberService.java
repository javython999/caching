package com.errday.caching.member;

public interface MemberService {

    Member findByMemberId(Long memberId);
    Member findByName(String name);
    Member save(String name, int age);
}
