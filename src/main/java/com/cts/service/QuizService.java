package com.cts.service;

import com.cts.dto.OptionDTO;
import com.cts.dto.QuestionDTO;
import com.cts.entity.Quiz;

import java.util.List;

public interface QuizService {

    String createQuiz(String category, int numQ, String title);
    List<QuestionDTO> getQuizById(int id);

    String submitQuiz(int id, List<OptionDTO> usersOptions);
}
