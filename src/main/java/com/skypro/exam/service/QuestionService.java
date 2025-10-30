package com.skypro.exam.service;

import com.skypro.exam.model.Question;
import java.util.List;

public interface QuestionService {
    List<Question> findAll();
    Question addQuestion(Question question);
    boolean removeQuestion(Question question);
}

