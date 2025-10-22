package com.pluralsight;

import java.time.LocalDateTime;

public class Employee {
    private int employeeId;
    private String name, department;
    private double payRate;
    private double hoursWorked;
    private double startTime;

    public Employee(int employeeId, String name, String department, double payRate, double hoursWorked) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.payRate = payRate;
        this.hoursWorked = hoursWorked;

    }

    public double getTotalPay() {
        double regularPay = this.payRate * this.getRegularHours();

        double overtimePay = (this.payRate * 1.5) * this.getOvertimeHours();

        return regularPay + overtimePay;
    }

    public double getRegularHours() {
        if (this.hoursWorked <= 40) {
            return this.hoursWorked;
        } else {
            return 40;
        }
    }

    public double getOvertimeHours() {
        if (this.hoursWorked > 40) {
            return this.hoursWorked - 40;
        } else {
            return 0;
        }
    }
    public void punchIn(double time){
        this.startTime = time;
    }
    public void punchOut(double time){
        this.hoursWorked += (time-this.startTime);
        this.startTime = -1;
    }
    public void punchIn(){
        LocalDateTime today = LocalDateTime.now();
        this.startTime = today.getHour() + today.getMinute() / 60.0;

    }
    public void punchOut(){
        LocalDateTime today = LocalDateTime.now();
        double time = today.getHour() + today.getMinute() / 60.0;
        this.hoursWorked += (time - this.startTime);
        this.startTime = -1;
    }

    public void punchTimeCard(double time) {

    if (this.startTime > -1) {
        this.hoursWorked += (time - this.startTime);
        this.startTime = 0;
    } else {
        this.startTime = time;
    }

}
    public void punchTimeCard() {
        LocalDateTime today = LocalDateTime.now();
        double time = today.getHour() + today.getMinute() / 60.0;

        if (this.startTime > -1) {
            this.hoursWorked += (time - this.startTime);
            this.startTime = 0;
        } else {
            this.startTime = time;
        }

    }
}