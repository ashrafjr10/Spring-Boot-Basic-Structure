package com.quiz.repository;

import com.quiz.model.Quiz;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    boolean existsByName(@NotNull(message = "Quiz name cannot be null") @Size(min = 3, max = 50, message = "Quiz name must be between 3 and 50 characters") String name);
}
