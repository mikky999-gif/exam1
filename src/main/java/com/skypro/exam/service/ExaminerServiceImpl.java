package com.skypro.exam.service;

import com.skypro.exam.model.Question;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {

        this.questionService = questionService;
    }

    @Override
    public List<Question> getQuestions(int amount) {
        List<Question> allQuestions = questionService.findAll();

        Collections.shuffle(allQuestions);

        return allQuestions.stream()
                .limit(amount)
                .collect(Collectors.toList());
    }
}