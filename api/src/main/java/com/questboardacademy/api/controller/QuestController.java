package com.questboardacademy.api.controller;

import com.questboardacademy.api.entity.Difficulty;
import com.questboardacademy.api.entity.Quest;
import com.questboardacademy.api.entity.QuestStatus;
import com.questboardacademy.api.service.QuestService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quests")
@CrossOrigin(origins = "http://localhost:5173")
public class QuestController {

    private final QuestService questService;

    public QuestController(QuestService questService) {
        this.questService = questService;
    }

    @GetMapping
    public List<Quest> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) QuestStatus status,
            @RequestParam(required = false) Difficulty difficulty
    ) {
        return questService.getAll(search, status, difficulty);
    }

    @GetMapping("/{id}")
    public Quest getById(@PathVariable Long id) {
        return questService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Quest> create(@Valid @RequestBody Quest quest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(questService.create(quest));
    }

    @PatchMapping("/{id}/status")
    public Quest updateStatus(@PathVariable Long id, @Valid @RequestBody UpdateStatusRequest request) {
        return questService.updateStatus(id, request.status());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        questService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats")
    public StatsResponse getStats() {
        return questService.getStats();
    }
    public record UpdateStatusRequest(@NotNull QuestStatus status) {}
    public record StatsResponse(long total, long open, long inProgress, long completed, long urgent) {}
}