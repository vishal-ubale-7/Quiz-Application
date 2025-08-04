package com.uv.Controller;

import com.uv.Entity.Quiz;
import com.uv.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController
{
    @Autowired
    private QuizService quizService;

    @PostMapping("/add")
    public ResponseEntity<Quiz> createQuiz(@RequestBody Quiz quiz)
    {
        return ResponseEntity.ok(quizService.createQuiz(quiz));
    }

    @GetMapping
    public List<Quiz> getAll() {
        return quizService.getAllQuizzes();
    }

    @GetMapping("/{id}")
    public Quiz getQuiz(@PathVariable Long id) {
        return quizService.getQuiz(id);
    }

    // Delete question from quiz
    @DeleteMapping("/questions/{questionId}")
    public ResponseEntity<String> deleteQuestion(@PathVariable Long questionId) {
        quizService.deleteQuestionFromQuiz(questionId);
        return ResponseEntity.ok("Question deleted successfully.");
    }
}
