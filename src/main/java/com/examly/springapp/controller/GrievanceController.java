package com.examly.springapp.controller;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    private final GrievanceService service;

    public GrievanceController(GrievanceService service) {
        this.service = service;
    }

    // POST → 400 if no body
    @PostMapping
    public ResponseEntity<?> createGrievance(@RequestBody(required = false) Grievance body) {
        if (body == null) {
            return ResponseEntity.badRequest().build();
        }
        Grievance saved = service.create(body);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // GET ALL → 204 No Content when empty
    @GetMapping
    public ResponseEntity<?> getAllGrievances() {
        List<Grievance> all = service.all();
        if (all == null || all.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(all);
    }

    // GET BY ID → 404 Not Found with message
    @GetMapping("/{id}")
    public ResponseEntity<?> getGrievanceById(@PathVariable Long id) {
        Grievance g = service.get(id);
        if (g == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Grievance not found");
        }
        return ResponseEntity.ok(g);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<?> updateGrievance(@PathVariable Long id, @RequestBody Grievance body) {
        Grievance updated = service.update(id, body);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGrievance(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
