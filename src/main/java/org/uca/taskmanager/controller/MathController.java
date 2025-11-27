package org.uca.taskmanager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.uca.taskmanager.service.MathService;
import org.uca.taskmanager.model.Math;

@RestController
@RequestMapping("/math")
public class MathController {

    @Autowired
    private MathService mathservice;

    @GetMapping("/add")
    public double Add(@RequestBody Math mathParams) {
        return mathservice.AddTwoRationalNumbers(mathParams.getA(), mathParams.getB());
    }

    @GetMapping("/multiply")
    public double Multiply(@RequestBody Math mathParams) {
        return mathservice.MultiplyRationalNumbers(mathParams.getA(), mathParams.getB());
    }

    @GetMapping("/subtract")
    public double Subtract(@RequestBody Math mathParams) {
        return mathservice.SubtractTwoRationalNumbers(mathParams.getA(), mathParams.getB());
    }

    @GetMapping("/divide")
    public double Divide(@RequestBody Math mathParams) {
        return mathservice.DivisionRationalNumbers(mathParams.getA(), mathParams.getB());
    }
}
