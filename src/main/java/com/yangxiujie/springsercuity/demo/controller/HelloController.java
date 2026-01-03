package com.yangxiujie.springsercuity.demo.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: 杨秀杰
 * @CreateTime: 2026-01-03
 * @Description:
 * @Version: 1.0
 */

@RestController
@Slf4j
public class HelloController {


    @GetMapping("/hello")
    public String helloWorld() {
        log.info("@@@");
        return "Hello World";
    }
}