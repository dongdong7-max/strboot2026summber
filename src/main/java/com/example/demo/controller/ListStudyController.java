package com.example.demo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

@org.springframework.web.bind.annotation.RestController
public class ListStudyController {
    List<String> users = new ArrayList<>();
    @GetMapping("/list-study")
    public String study(){
        users.add("김하준");
        users.add("김진성");
        users.add("윤유원");

        System.out.println(users);
        String secondUser = users.get(1);
        System.out.println("두 번째 유저: " + secondUser); // 이성호
        System.out.println("전체 유저 수: " + users.size()); // 4

        // 4. 데이터 수정 (set)
        users.set(2, "gkgus");
        System.out.println("--- [2] 3번 인덱스 수정 후 ---");
        System.out.println(users); // [김하준, 이성호, 박성은, 한결]

        // 5. 데이터 삭제 (remove)
        // 인덱스로 지우기
        users.remove("김하준");

        return "완료";
    }
}
