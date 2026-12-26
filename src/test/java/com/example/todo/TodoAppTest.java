package com.example.todo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TodoAppTest {

    @Test
    void addTaskIncreasesList() {
        TodoApp app = new TodoApp();
        app.add("Купить молоко");
        assertEquals(1, app.list().size());
    }

    @Test
    void removeExistingTask() {
        TodoApp app = new TodoApp();
        Task t = app.add("Позвонить");
        assertTrue(app.remove(t.getId()));
        assertTrue(app.list().isEmpty());
    }

    @Test
    void removeMissingTaskReturnsFalse() {
        TodoApp app = new TodoApp();
        assertFalse(app.remove(999));
    }
}