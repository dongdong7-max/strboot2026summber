package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("") // 이렇게 공백으로도 남길 수 있다.
@Controller
public class DefaultController {

    @RequestMapping("/add")
    public String add(int a, int b, Model model){  // Model model은 왜 넣는 것. 그리고 어떤 기능 제공?
//        System.out.println("a: " + a);
//        System.out.println("b : "+ b);
//
//        int sum = a + b;
//        model.addAttribute("sum", sum); // 키, value 형태. 키는 string, obj는 어떤 obj든 주고 싶은 거 다 가능. 이 코드의 기능은?
        return "add";
    }

    @RequestMapping("/board")

    public String board(@RequestParam String title, String content, Model model){  // Model model은 왜 넣는 것. 그리고 어떤 기능 제공?
//        System.out.println("a: " + a);
//        System.out.println("b : "+ b);
//
//        int board = a * b;
        model.addAttribute("board", 112233); // 키, value 형태. 키는 string, obj는 어떤 obj든 주고 싶은 거 다 가능. 이 코드의 기능은?
        return "board";
    }
}
