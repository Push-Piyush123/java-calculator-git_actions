package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Calculator cal =new Calculator();

        System.out.println("Additon "+cal.add(10,5));
        System.out.println("substraction "+cal.subtract(10,5));
        System.out.println("multiply  "+cal.multiply(10,5));
        System.out.println("division "+cal.divide(10,5));

    }
}