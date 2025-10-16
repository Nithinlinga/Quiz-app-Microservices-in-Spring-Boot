package com.cts.service;

import com.cts.entity.Question;

import java.util.List;

public interface QuestionService {
    public List<Question> getAllQuestions();
    public List<Question> getQuestionsByCategory(String category);

    Question addQuestion(Question question);
}
