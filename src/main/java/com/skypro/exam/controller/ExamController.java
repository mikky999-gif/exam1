package com.skypro.exam.controller;

import com.skypro.exam.model.Question;
import com.skypro.exam.service.ExaminerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/exam")
public class ExamController {

    private final ExaminerService examinerService;

    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }

    @GetMapping("/get/{amount}")
    public ResponseEntity<List<Question>> getQuestions(@PathVariable int amount) {
        List<Question> allQuestions = examinerService.getQuestions(amount);

        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Количество запрашиваемых вопросов превышает доступные.");
        }

        return ResponseEntity.ok(allQuestions);
    }
}