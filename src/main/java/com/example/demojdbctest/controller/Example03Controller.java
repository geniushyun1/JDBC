package com.example.demojdbctest.controller;


import org.springframework.ui.Model;
import com.example.demojdbctest.domain.Member;
import com.example.demojdbctest.repository.MemberRepository03;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/exam03")
public class Example03Controller {
    @Autowired
    MemberRepository03 repository;

    @GetMapping
    public String viewHomePage(Model model) {
        Iterable< Member > memberList = repository.selectMethod();
        model.addAttribute("memberList",memberList);
        return "viewPage03";

    }
}
