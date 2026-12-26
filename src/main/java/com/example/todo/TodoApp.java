package com.example.todo;

import java.util.ArrayList;
import java.util.List;

public class TodoApp {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task add(String title) {
        Task t = new Task(nextId++, title);
        tasks.add(t);
        return t;
    }

    public boolean remove(int id) {
        return tasks.removeIf(t -> t.getId() == id);
    }

    public List<Task> list() {
        return tasks;
    }

    public static void main(String[] args) {
        TodoApp app = new TodoApp();

        if (args.length == 0) {
            System.out.println("Usage: todo <add|list|remove> [arg]");
            return;
        }

        switch (args[0]) {
            case "add" -> {
                if (args.length < 2) {
                    System.out.println("Введите название задачи");
                } else {
                    System.out.println("Добавлено: " + app.add(args[1]));
                }
            }
            case "list" -> app.list().forEach(System.out::println);
            case "remove" -> {
                if (args.length < 2) {
                    System.out.println("Введите id задачи");
                } else {
                    int id = Integer.parseInt(args[1]);
                    System.out.println(app.remove(id) ? "Удалено " + id : "Не найдено " + id);
                }
            }
            default -> System.out.println("Неизвестная команда: " + args[0]);
        }
    }
}