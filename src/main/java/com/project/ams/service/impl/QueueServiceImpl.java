package com.project.ams.service.impl;

import com.project.ams.service.QueueService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.Queue;

@Service
@AllArgsConstructor
public class QueueServiceImpl implements QueueService {
    private final Queue<String> customerQueue = new LinkedList<>();

    @Override
    public void enqueue(String name) {
        customerQueue.offer(name);
    }

    @Override
    public String dequeue() {
        return customerQueue.poll();
    }

    @Override
    public String peek() {
        return customerQueue.peek();
    }

    @Override
    public int size() {
        return customerQueue.size();
    }

    @Override
    public ResponseEntity<?> clear() {
        customerQueue.clear();
        return null;
    }
}
