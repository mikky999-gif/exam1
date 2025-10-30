package com.skypro.exam.test;

import com.skypro.exam.model.Question;
import com.skypro.exam.service.JavaQuestionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JavaQuestionServiceTest {

    private JavaQuestionService javaQuestionService;

    @BeforeEach
    void setup() {
        javaQuestionService = new JavaQuestionService(); // Создаем экземпляр сервиса
    }

    @Test
    void testAddQuestion() {

        Question question = new Question("Что такое полиморфизм?", "Способность объектов иметь разные формы");

        Question addedQuestion = javaQuestionService.addQuestion(question);

        assertThat(addedQuestion).isEqualTo(question);
    }

    @Test
    void testFindAll() {

        Question q1 = new Question("Что такое полиморфизм?", "Способность объектов иметь разные формы");
        Question q2 = new Question("Что такое наследование?", "Механизм повторного использования кода");

        javaQuestionService.addQuestion(q1);
        javaQuestionService.addQuestion(q2);

        List<Question> foundQuestions = javaQuestionService.findAll();
        assertThat(foundQuestions).containsExactlyInAnyOrder(q1, q2);
    }

    @Test
    void testRemoveQuestion() {

        Question question = new Question("Что такое инкапсуляция?", "Скрытие внутренней реализации объекта");
        javaQuestionService.addQuestion(question);

        boolean result = javaQuestionService.removeQuestion(question);

        assertTrue(result);
        assertThat(javaQuestionService.findAll()).doesNotContain(question);
    }

    @Test
    void testRemoveNonExistingQuestion() {

        Question nonExistentQuestion = new Question("Некорректный вопрос", "Некорректный ответ");

        boolean result = javaQuestionService.removeQuestion(nonExistentQuestion);

        assertFalse(result);
    }
}