package com.cts.service.impl;

import com.cts.dto.OptionDTO;
import com.cts.dto.QuestionDTO;
import com.cts.entity.Question;
import com.cts.entity.Quiz;
import com.cts.repository.QuestionRepository;
import com.cts.repository.QuizRepository;
import com.cts.service.QuizService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class QuizServiceImpl implements QuizService {
    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;
    private final ModelMapper mapper;
    @Override
    public String createQuiz(String category, int numQ, String title) {
        Quiz quiz = new Quiz();
        quiz.setTitle(title);

        List<Question> allQuestionByCat = questionRepository.getRandomQuestionByCategory(category, numQ);
        quiz.setQuestions(allQuestionByCat);

        Quiz savedQuiz = quizRepository.save(quiz);

        return "Quiz created successfully with id " + savedQuiz.getId();
    }

    @Override
    public List<QuestionDTO> getQuizById(int id) {
        Quiz quiz= quizRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Quiz not found by Id: "+id));
        List<Question> quizQuestions=quiz.getQuestions();
        return quizQuestions
                .stream()
                .map(question -> mapper.map(question,QuestionDTO.class))
                .toList();
    }

    @Override
    public String submitQuiz(int id, List<OptionDTO> usersOptions) {
        int noOfCorrect=0;
        Quiz quiz=quizRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Quiz not found Id: "+id));
        List<Question> questions=quiz.getQuestions();
        int i=0;
        for(OptionDTO op: usersOptions){
            if(op.getResponse().equals(questions.get(i).getRightAnswer()))
                noOfCorrect++;
            i++;
        }

        return "Total Right Answers are: "+noOfCorrect;
    }

}
