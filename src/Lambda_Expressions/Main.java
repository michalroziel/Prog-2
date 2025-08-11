package Lambda_Expressions;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

import java.util.function.IntToDoubleFunction;

public class Main {
    public static void main(String[] args) {
            Calculator calc = new Calculator();
            int x = 20;
            int y = 10;

            int addition = calc.compute(x, y, new BinaryOperation() {
                public int apply(int a, int b) {
                    return a + b;
                }
            });
        System.out.println("Addition:" +addition);

            int subtract = calc.compute(x, y, new BinaryOperation() {
                public int apply(int a, int b) {
                    return a - b;
                }
            });
        System.out.println("Subtraction:" +subtract);

            int multiply = calc.compute(x, y, new BinaryOperation() {
                public int apply(int a, int b) {
                    return a * b;
                }
            });
        System.out.println("Multiplication:" +multiply);

            int divide = calc.compute(x, y, new BinaryOperation() {
                public int apply(int a, int b) {
                    return a / b;
                }
            });
        System.out.println("Division:" +divide);


        IntToDoubleFunction i = (abc) -> {return Math.sin(x);};
        System.out.println(i.applyAsDouble(2));
    }


    }
