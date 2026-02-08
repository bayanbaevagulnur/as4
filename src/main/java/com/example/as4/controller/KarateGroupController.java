package com.example.as4.controller;

import com.example.as4.model.dto.KarateGroupDTO;
import com.example.as4.service.KarateGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/karategroups")
public class KarateGroupController {

    private final KarateGroupService karategroupService;

    @Autowired
    public KarateGroupController(KarateGroupService karategroupService) {
        this.karategroupService = karategroupService;
    }
    @PostMapping
    public ResponseEntity<KarateGroupDTO> create(@RequestBody KarateGroupDTO dto) {
        return ResponseEntity.ok(karategroupService.create(dto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<KarateGroupDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(karategroupService.getById(id));
    }
    @GetMapping
    public ResponseEntity<List<KarateGroupDTO>> getAll() {
        return ResponseEntity.ok(karategroupService.getAll());
    }
    @PutMapping("/{id}")
    public ResponseEntity<KarateGroupDTO> update(@PathVariable Long id,
                                              @RequestBody KarateGroupDTO dto) {
        return ResponseEntity.ok(karategroupService.update(id, dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        karategroupService.delete(id);
        return ResponseEntity.ok().build();
    }
}

