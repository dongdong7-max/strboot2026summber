package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Controller
public class SampleController {
    @ResponseBody
    @RequestMapping("/assignment")

    public String assignment1(){

//        int int_0 = 0; // 자바 초깃값 0.
//        double double_a0 = 0.0; // 초깃값 0.0
//        String str_a0 = ""; // 초깃값 null
//        boolean bool_a0 = false;
//
//        // 배열
//        int[] arr_a0 = new int[10];
//        int[] arr_a1 = {1, 2, 3};
//        int sum = 0;
//        // 반복문
//        for (int i=0; i<arr_a0.length;i++){
//            int each = arr_a0[i];
//            sum += each;
//        }
//
//        for (int each : arr_a0){
//            sum += each;
//        }
//        System.out.println("sum="+sum);
//
//        //조건문
//        if (sum < 10){
//
//        }else if (sum > 10){
//
//        }else{
//
//        }
//
//        //자료구조 Map
//        Map<String, Object> a_map = new HashMap<>();
//        a_map.put("a", sum);
//        System.out.println("1a ? ="+a_map.get("a"));
//        a_map.remove("a");
//        System.out.println("2 a ?="+a_map.get("a"));
//        System.out.println("2 a ?="+a_map.get("b"));
//        Object aaa = (int) a_map.get("a");
//
//        //List
//        List<String> aaaList = new ArrayList<>();
//        aaaList.add("123");
//        aaaList.add("124");
//        aaaList.add("125");
//        aaaList.add("126");
//        aaaList.remove(1);
//        for (int i=0; i<aaaList.size();i++){
//            String each = aaaList.get(i);
//            System.out.println(each);
//        }
//        for (String each : aaaList){
//            System.out.println(each);
//        }

        for (int i=1; i < 10; i++){
            for (int j=1; j < 10; j++){
                System.out.println(i + "*" +  j + "=" + i * j);
            }

        }

        return "완료";
    }
}
