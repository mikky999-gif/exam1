package com.skypro.exam.model;

import java.util.List;
import java.util.Random;

public class QuestionRandom {
    private final List<Question> questions;
    private final Random randomGenerator = new Random();

    public QuestionRandom(List<Question> questions) {
        this.questions = questions;
    }

    public Question getRandomQuestion() {
        if (questions == null || questions.isEmpty()) {
            return null;
        }
        int randomIndex = randomGenerator.nextInt(questions.size());
        return questions.get(randomIndex);
    }
}

