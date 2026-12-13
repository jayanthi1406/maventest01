
package com.example.maven_test01;

public class Calculator {

    private int unusedField = 100;

    public int add(int a, int b) {
        int unusedValue = 50;
        return a + b;
    }

    public int subtract(int a, int b) {
        if (a > b) {
            return a - b;
        } else {
            return a - b;
        }
    }

    public void emptyMethod() {
    }

    public void printResult() {
        System.out.println("Calculation complete");
        System.out.println("Calculation complete");
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(10, 5));
        System.out.println(c.subtract(10, 5));
    }
}
