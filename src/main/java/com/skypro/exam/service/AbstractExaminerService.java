package com.skypro.exam.service;

import com.skypro.exam.model.Question;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public abstract class AbstractExaminerService implements ExaminerService {

    protected final QuestionService questionService;

    public AbstractExaminerService(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public List<Question> getQuestions(int amount) {
        List<Question> allQuestions = questionService.findAll();

        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Количество запрашиваемых вопросов превышает доступные.");
        }

        Collections.shuffle(allQuestions);
        return allQuestions.stream()
                .limit(amount)
                .collect(Collectors.toList());
    }
}

