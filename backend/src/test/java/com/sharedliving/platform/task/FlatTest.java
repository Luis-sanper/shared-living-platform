package com.sharedliving.platform.task;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FlatTest {

    @Test
    void shouldAddRoomToFlat() {
        Flat flat = new Flat(
                null,
                "Test Flat",
                null,
                "Test description"
        );

        Room room = new Room(
                1L,
                "Room 1",
                null,
                "Main bedroom"
        );

        flat.addRoom(room);

        assertEquals(1, flat.getRooms().size());
        assertTrue(flat.getRooms().contains(room));
    }
}