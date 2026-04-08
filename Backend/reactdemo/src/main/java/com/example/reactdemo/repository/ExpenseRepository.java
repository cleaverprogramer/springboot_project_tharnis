package com.example.reactdemo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import com.example.reactdemo.model.Expense;

public interface ExpenseRepository extends MongoRepository<Expense, String> {
    List<Expense> findByEventId(String eventId);
}