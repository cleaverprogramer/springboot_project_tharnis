package com.example.reactdemo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.reactdemo.model.Event;

public interface EventRepository extends MongoRepository<Event, String> {
}