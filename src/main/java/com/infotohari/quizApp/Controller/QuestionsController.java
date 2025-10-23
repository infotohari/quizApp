package com.infotohari.quizApp.Controller;

import com.infotohari.quizApp.Model.Question;
import com.infotohari.quizApp.Service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionsController {

    private final QuestionService questionService ;

    QuestionsController(QuestionService questionService){
        this.questionService = questionService;
    }

    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
        return  questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public List<Question> getQuestionsByCategory(@PathVariable("category") String category){
        return questionService.getQuestionsByCategory(category);
    }
    @PostMapping("addQuestion")
    public String addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);
    }

    @DeleteMapping("deleteQuestion")
    public String deleteQuestion(@RequestBody Question question){
        return questionService.deleteQuestion(question);
    }

    @DeleteMapping("deleteByID/{Id}")
    public String deleteQuestionByIddeleteQuestionById(@PathVariable("Id") Integer Id){
        return questionService.deleteQuestionById(Id);
    }

    @PutMapping("replaceQuestion")
    public String replaceQuestion(@RequestBody Question question) {
        return questionService.replaceQuestion(question);
    }

}
