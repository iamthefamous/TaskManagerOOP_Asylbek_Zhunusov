package org.uca.taskmanager.service;

import org.springframework.stereotype.Service;

@Service
public class MathService {
    public double AddTwoRationalNumbers(double a, double b){
        return a + b;
    }
    public double MultiplyRationalNumbers(double a, double b){
        return a * b;
    }
    public double SubtractTwoRationalNumbers(double a, double b){
        return a - b;
    }
    public double DivisionRationalNumbers(double a, double b){
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a / b;
    }
}
