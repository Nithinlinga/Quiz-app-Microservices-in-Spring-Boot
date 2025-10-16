package com.cts.controller;

import com.cts.dto.OptionDTO;
import com.cts.dto.QuestionDTO;
import com.cts.entity.Quiz;
import com.cts.service.QuizService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/quiz")
@AllArgsConstructor
public class QuizController {
    private final QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String category,@RequestParam int numQ,@RequestParam String title){
         String quiz=quizService.createQuiz(category,numQ,title);
        return new ResponseEntity<>(quiz, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<List<QuestionDTO>> getQuizById(@PathVariable int id){
        List<QuestionDTO> questions=quizService.getQuizById(id);
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<String> submitQuiz(@PathVariable int id, @RequestBody List<OptionDTO> usersOptions){

        String response=quizService.submitQuiz(id,usersOptions);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

}
