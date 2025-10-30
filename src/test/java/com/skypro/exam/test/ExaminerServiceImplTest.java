package com.skypro.exam.test;

import com.skypro.exam.model.Question;
import com.skypro.exam.service.ExaminerServiceImpl;
import com.skypro.exam.service.JavaQuestionService;
import com.skypro.exam.service.QuestionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ExaminerServiceImplTest {

    private ExaminerServiceImpl examinerService;
    private QuestionService mockQuestionService;

    @BeforeEach
    void setup() {
        mockQuestionService = new JavaQuestionService();
        examinerService = new ExaminerServiceImpl(mockQuestionService);
    }

    @Test
    void testGetQuestionsUnique() {

        Question q1 = new Question("Вопрос 1", "Ответ 1");
        Question q2 = new Question("Вопрос 2", "Ответ 2");
        Question q3 = new Question("Вопрос 3", "Ответ 3");
        mockQuestionService.addQuestion(q1);
        mockQuestionService.addQuestion(q2);
        mockQuestionService.addQuestion(q3);

        List<Question> result = examinerService.getQuestions(2);

        assertThat(result).hasSize(2);
        assertThat(result).containsOnlyElementsOf(Arrays.asList(q1, q2, q3));
    }

    @Test
    void testGetMoreQuestionsThanAvailableThrowsException() {

        Question q1 = new Question("Вопрос 1", "Ответ 1");
        Question q2 = new Question("Вопрос 2", "Ответ 2");
        mockQuestionService.addQuestion(q1);
        mockQuestionService.addQuestion(q2);

        Throwable thrown = catchThrowable(() -> examinerService.getQuestions(3));

        assertThat(thrown).isInstanceOf(ResponseStatusException.class)
                .extracting(e -> ((ResponseStatusException)e).getReason())
                .isEqualTo("Количество запрашиваемых вопросов превышает доступные.");
    }

    @Test
    void testGetLessOrEqualAmountReturnsCorrectNumber() {
        Question q1 = new Question("Вопрос 1", "Ответ 1");
        Question q2 = new Question("Вопрос 2", "Ответ 2");
        Question q3 = new Question("Вопрос 3", "Ответ 3");
        mockQuestionService.addQuestion(q1);
        mockQuestionService.addQuestion(q2);
        mockQuestionService.addQuestion(q3);

        List<Question> result = examinerService.getQuestions(2);

        assertThat(result).hasSize(2);
    }

    @Test
    void testGetExactAmount() {
        Question q1 = new Question("Вопрос 1", "Ответ 1");
        Question q2 = new Question("Вопрос 2", "Ответ 2");
        Question q3 = new Question("Вопрос 3", "Ответ 3");
        mockQuestionService.addQuestion(q1);
        mockQuestionService.addQuestion(q2);
        mockQuestionService.addQuestion(q3);

        List<Question> result = examinerService.getQuestions(3);

        assertThat(result).hasSize(3);
    }
}