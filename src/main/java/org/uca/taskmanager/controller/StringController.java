package org.uca.taskmanager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.uca.taskmanager.service.StringService;

@RestController
@RequestMapping("/string")
public class StringController {

    @Autowired
    private StringService stringService;

    @GetMapping("/reverse")
    public String reverseString(@RequestParam String input) {
        return stringService.StringReverse(input);
    }

    @GetMapping("/to-upper")
    public String toUpperCase(@RequestParam String input) {
        return stringService.StringToUpper(input);
    }

    @GetMapping("/count-vowels")
    public int countVowels(@RequestParam String input) {
        return stringService.CountVowels(input);
    }
}
