package com.quiz.controller;

import com.quiz.dto.CommonResponse;
import com.quiz.dto.CreateQuizRequestDTO;
import com.quiz.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/quiz")
@RestController
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping("/create")
    public CommonResponse createQuiz(@RequestBody @Valid CreateQuizRequestDTO request) {
        CommonResponse response = quizService.createQuiz(request);
        return new CommonResponse(response.getStatus(), response.getMessage());
    }
}
