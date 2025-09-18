package com.project.ams.service;

import org.springframework.http.ResponseEntity;

public interface QueueService {
    void enqueue(String name);
    String dequeue();
    String peek();
    int size();
    ResponseEntity<?> clear();
}
