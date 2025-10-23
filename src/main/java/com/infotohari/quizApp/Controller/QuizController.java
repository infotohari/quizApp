package com.infotohari.quizApp.Controller;

import com.infotohari.quizApp.Model.Question;
import com.infotohari.quizApp.Model.QuestionWrapper;
import com.infotohari.quizApp.Model.Response;
import com.infotohari.quizApp.Service.QuizService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    private final QuizService quizService;

    QuizController(QuizService quizService){
        this.quizService = quizService;
    }

    @PostMapping("create")
   public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam Integer numQ, @RequestParam String title){
        return quizService.createQuiz(category, numQ, title);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable("id") Integer id){
        return quizService.getQuizQuestions(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable("id") Integer id, @RequestBody List<Response> response){
        return quizService.calculateResult(id, response);
    }

}
