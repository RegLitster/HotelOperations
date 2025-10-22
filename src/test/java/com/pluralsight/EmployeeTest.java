package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @Test
    void punchIn() {
        Employee e = new Employee(2,"Guy","Tech",7.25,40);


    }

    @Test
    void punchOut_should_equal_time_in_minus_time_out() {
        Employee e = new Employee(2,"Guy","Tech",7.25,40);

        e.punchOut(12);
        e.punchIn(17);
        int expected = 5;
        int actual = 17-12;

        assertEquals(expected,actual);

    }
}