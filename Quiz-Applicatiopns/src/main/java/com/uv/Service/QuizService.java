package com.uv.Service;

import com.uv.Entity.Quiz;
import com.uv.Repository.QuestionRepository;
import com.uv.Repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService
{

    @Autowired
    private QuizRepository quizRepo;
    @Autowired
    private QuestionRepository questionRepo;

    public Quiz createQuiz(Quiz quiz) {
        return quizRepo.save(quiz);
    }

    public List<Quiz> getAllQuizzes() {
        return quizRepo.findAll();
    }

    public Quiz getQuiz(Long id) {
        return quizRepo.findById(id).orElseThrow();
    }
    // Delete a question by ID from a quiz
    public void deleteQuestionFromQuiz(Long questionId) {
        questionRepo.deleteById(questionId);
    }
}
