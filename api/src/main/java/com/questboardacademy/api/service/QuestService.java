package com.questboardacademy.api.service;

import com.questboardacademy.api.controller.QuestController;
import com.questboardacademy.api.entity.Difficulty;
import com.questboardacademy.api.entity.Quest;
import com.questboardacademy.api.entity.QuestStatus;
import com.questboardacademy.api.repository.QuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestService {

    private final QuestRepository questRepository;

    public QuestService(QuestRepository questRepository) {
        this.questRepository = questRepository;
    }

    public List<Quest> getAll(String search, QuestStatus status, Difficulty difficulty) {
        String normalizedSearch = (search == null) ? null : search.toLowerCase();
        return questRepository.searchQuests(normalizedSearch, status, difficulty);
    }

    public Quest getById(Long id) {
        return questRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quest not found with id " + id));
    }

    public Quest create(Quest quest) {
        quest.setId(null);
        return questRepository.save(quest);
    }

    public Quest updateStatus(Long id, QuestStatus status) {
        Quest quest = getById(id);
        quest.setStatus(status);
        return questRepository.save(quest);
    }

    public void delete(Long id) {
        if (!questRepository.existsById(id)) {
            throw new RuntimeException("Quest not found with id " + id);
        }
        questRepository.deleteById(id);
    }

    public QuestController.StatsResponse getStats() {
        long total = questRepository.count();
        long open = questRepository.countByStatus(QuestStatus.OPEN);
        long inProgress = questRepository.countByStatus(QuestStatus.IN_PROGRESS);
        long completed = questRepository.countByStatus(QuestStatus.COMPLETED);
        long urgent = questRepository.countByUrgentTrue();

        return new QuestController.StatsResponse(total, open, inProgress, completed, urgent);
    }
}