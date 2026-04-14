package com.questboardacademy.api.repository;

import com.questboardacademy.api.entity.Difficulty;
import com.questboardacademy.api.entity.Quest;
import com.questboardacademy.api.entity.QuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface QuestRepository extends JpaRepository<Quest, Long> {

    @Query("""
        SELECT q
        FROM Quest q
        WHERE (:search IS NULL OR :search = '' OR
               LOWER(q.title) LIKE CONCAT('%', :search, '%') OR
               LOWER(q.clientName) LIKE CONCAT('%', :search, '%'))
          AND (:status IS NULL OR q.status = :status)
          AND (:difficulty IS NULL OR q.difficulty = :difficulty)
        ORDER BY q.id DESC
    """)
    List<Quest> searchQuests(
            @Param("search") String search,
            @Param("status") QuestStatus status,
            @Param("difficulty") Difficulty difficulty
    );

    long countByStatus(QuestStatus status);

    long countByUrgentTrue();
}