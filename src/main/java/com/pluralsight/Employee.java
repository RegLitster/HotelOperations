package com.pluralsight;
//*Modify the Employee class to add a punchIn and punchOut methods. Each
//time the employee punches in, we track their start time.
//When they punch out, we calculate how many hours they have worked and add
//that time to their hours worked.
//To keep the math simple for now, each function will take a double as an input
//argument.
//punchIn(double time)
//punchOut(double time)

public class Employee {
    private int employeeId;
    private String name, department;
    private double payRate;
    private double hoursWorked;
    private double startTime;
    private boolean isPunchIn;
    private double punchoutTime;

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
//    public void punchIn(double time){
//    this.startTime = time;
//    }
//    public void punchOut(double time){
//        this.hoursWorked += (time-this.startTime);
//        this.startTime = 0;
//    }
    public double punchTimeCard() {
        double time = 0;
        if (!isPunchIn) {
            this.punchoutTime = time;
            this.isPunchIn = true;
        }
        else if(time>punchoutTime){
            double shiftHours = this.punchoutTime - time;
            this.hoursWorked = this.hoursWorked + shiftHours;
            return shiftHours;
        }
        return time;
    }
}