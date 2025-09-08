package com.example.demojdbctest.repository;

import com.example.demojdbctest.domain.Member;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MemberRepository03 extends JpaRepository<Member, Integer> {
    @Transactional
    @Query(value = "select entity from Member entity")
    public List<Member> selectMethod();

}
