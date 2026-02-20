package com.quiz.service;

import com.quiz.constants.AppConstants;
import com.quiz.dto.CommonResponse;
import com.quiz.dto.CreateQuizRequestDTO;
import com.quiz.model.Quiz;
import com.quiz.repository.QuizRepository;
import org.springframework.stereotype.Service;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public CommonResponse createQuiz(CreateQuizRequestDTO request) {

        if (quizRepository.existsByName(request.getName()))
            return new CommonResponse(AppConstants.STATUS_BAD_REQUEST, String.format(AppConstants.MESSAGE_EXISTS, "Quiz"));

        Quiz quiz = Quiz.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
        quizRepository.save(quiz);
        return new CommonResponse(AppConstants.STATUS_SUCCESS, String.format(AppConstants.MESSAGE_CREATED, "Quiz"));
    }
}
