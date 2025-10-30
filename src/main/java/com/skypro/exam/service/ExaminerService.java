package com.skypro.exam.service;

import com.skypro.exam.model.Question;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

public interface ExaminerService {
    List<Question> getQuestions(int amount) throws ResponseStatusException;
}

