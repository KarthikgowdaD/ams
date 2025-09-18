package com.project.ams.controller;

import com.project.ams.service.QueueService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("api/queue")
public class QueueController {

    private QueueService queueService;
    // ---- Queue simulation endpoints ----
    @PostMapping("/enqueue")
    public ResponseEntity<?> enqueue(@RequestParam String name) {
        queueService.enqueue(name);
        return ResponseEntity.ok(name + " added to queue.");
    }

    @PostMapping("/dequeue")
    public ResponseEntity<?> dequeue() {
        String name = queueService.dequeue();
        return ResponseEntity.ok(name == null ? "Queue empty" : name + " served (removed).");
    }

    @GetMapping("/peek")
    public ResponseEntity<?> peek() {
        String name = queueService.peek();
        return ResponseEntity.ok(name == null ? "Queue empty" : "Next: " + name);
    }

    @GetMapping("/size")
    public ResponseEntity<?> queueSize() {
        return ResponseEntity.ok(queueService.size());
    }

    @GetMapping("/clear")
    public ResponseEntity<?> queueClear() {
        return queueService.clear();
    }
}
