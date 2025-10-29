package com.skypro.exam.controller;

import com.skypro.exam.model.Question;
import com.skypro.exam.service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final QuestionService questionService;

    public JavaQuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addQuestion(
            @RequestParam("question") String question,
            @RequestParam("answer") String answer) {

        Question newQuestion = new Question(question, answer);
        questionService.addQuestion(newQuestion);
        return ResponseEntity.ok("Вопрос успешно добавлен.");
    }

    @DeleteMapping("/remove")
    public ResponseEntity<?> removeQuestion(
            @RequestParam("question") String question,
            @RequestParam("answer") String answer) {

        Question targetQuestion = new Question(question, answer);
        boolean removed = questionService.removeQuestion(targetQuestion);

        if (removed) {
            return ResponseEntity.ok("Вопрос удалён.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questions = questionService.findAll();
        return ResponseEntity.ok(questions);
    }
}