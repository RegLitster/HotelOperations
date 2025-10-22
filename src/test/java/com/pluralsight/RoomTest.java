package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    @Test
    void checkIn_should_isDirty_true_and_isOccupied_true() {
        // arrange
        Room r = new Room(1,100);
        // act
        r.checkIn();
        // assert
        assertTrue(r.isDirty());
        assertTrue(r.isOccupied());
    }

    @Test
    void checkOut_should_make_room_dirty() {
        Room r = new Room(1,100);

        r.checkOut();

        assertTrue(r.isDirty());
    }

    @Test
    void cleanRoom_should_make_room_clean() {
        Room r = new Room(1,100);

        r.cleanRoom();

        assertFalse(r.isDirty());
    }
}