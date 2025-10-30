package com.skypro.exam.controller;

import com.skypro.exam.model.Question;
import com.skypro.exam.service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final QuestionService questionService;

    public JavaQuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/add")
    public Question addQuestion(@RequestBody Question question, @RequestBody Question answer) {
        return questionService.addQuestion(question);
    }

    @DeleteMapping("/remove")
    public Question removeQuestion(@RequestBody Question question, @RequestBody Question answer) {
        return questionService.addQuestion(question);
    }

    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questions = questionService.findAll();
        return ResponseEntity.ok(questions);
    }
}

