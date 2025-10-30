package com.skypro.exam.service;

import com.skypro.exam.model.Question;
import org.springframework.stereotype.Service;

import java.util.LinkedHashSet;
import java.util.List;

@Service
public class JavaQuestionService implements QuestionService {

    private final LinkedHashSet<Question> questions = new LinkedHashSet<>();

    @Override
    public List<Question> findAll() {
        return List.copyOf(questions);
    }

    @Override
    public Question addQuestion(Question question) {
        questions.add(question);
        return question;
    }

    @Override
    public boolean removeQuestion(Question question) {
        return questions.remove(question);
    }
}

