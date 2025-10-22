package com.pluralsight;

public class Main {
    public static void main(String[] args){
        Employee e = new Employee(1,"Guy","HR",10,10);
        e.punchIn();
        e.punchOut();

        System.out.println(e.getRegularHours());
        System.out.println(e.getTotalPay());

    }
}