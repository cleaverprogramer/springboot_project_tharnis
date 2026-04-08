package com.example.reactdemo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.reactdemo.model.Event;
import com.example.reactdemo.model.Expense;
import com.example.reactdemo.repository.EventRepository;
import com.example.reactdemo.repository.ExpenseRepository;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api")
public class MainController {

    private final EventRepository eventRepo;
    private final ExpenseRepository expenseRepo;

    public MainController(EventRepository eventRepo, ExpenseRepository expenseRepo) {
        this.eventRepo = eventRepo;
        this.expenseRepo = expenseRepo;
    }

    // CREATE EVENT
    @PostMapping("/event")
    public Event createEvent(@RequestBody Event event) {
        return eventRepo.save(event);
    }

    // GET EVENTS
    @GetMapping("/event")
    public List<Event> getEvents() {
        return eventRepo.findAll();
    }

    // ADD EXPENSE
    @PostMapping("/expense")
    public Expense addExpense(@RequestBody Expense expense) {
        return expenseRepo.save(expense);
    }

    // GET EXPENSES BY EVENT
    @GetMapping("/expense/{eventId}")
    public List<Expense> getExpenses(@PathVariable String eventId) {
        return expenseRepo.findByEventId(eventId);
    }
    // UPDATE EXPENSE
    @PutMapping("/expense/{id}")
    public Expense updateExpense(@PathVariable String id, @RequestBody Expense expense) {
        expense.setId(id);
        return expenseRepo.save(expense);
    }

    // DELETE EXPENSE
    @DeleteMapping("/expense/{id}")
    public void deleteExpense(@PathVariable String id) {
        expenseRepo.deleteById(id);
    }
}