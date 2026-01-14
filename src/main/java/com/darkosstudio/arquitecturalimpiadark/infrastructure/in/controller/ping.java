package com.darkosstudio.arquitecturalimpiadark.infrastructure.in.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("hola")
public class ping {
    @GetMapping
    public String ping(){
        return "hola malcreado";
    }
}
