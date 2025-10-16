package com.cts.controller;

import com.cts.entity.Question;
import com.cts.service.QuestionService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@AllArgsConstructor
@RestController
@RequestMapping("api/v1/question")
public class QuestionController {

    private final QuestionService questionService;
    @PostMapping
    public ResponseEntity<Question> addQuestion(@RequestBody Question question){
        Question newQuestion=questionService.addQuestion(question);
        return new ResponseEntity<Question>(newQuestion,HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Question>> allQuestions() {
        return new ResponseEntity<List<Question>>(questionService.getAllQuestions(),HttpStatus.OK);
    }
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category){
    return new ResponseEntity<List<Question>>(questionService.getQuestionsByCategory(category), HttpStatus.OK);
    }
}
