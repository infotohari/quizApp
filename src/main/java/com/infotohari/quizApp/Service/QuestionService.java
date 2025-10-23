package com.infotohari.quizApp.Service;

import com.infotohari.quizApp.Model.Question;
import com.infotohari.quizApp.Repository.QuestionDao;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionService {

    private final QuestionDao questionDao;
    QuestionService(QuestionDao questionDao){
        this.questionDao = questionDao ;
    }

    public ResponseEntity<List<Question>> getAllQuestions(){
        return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
    }

    public List<Question> getQuestionsByCategory(String category){
//        return questionDao.findAll()
//                          .stream()
//                          .filter(question -> question.getCategory().equals(category))
//                          .collect(Collectors.toList());
//
        return questionDao.findByCategory(category);
        }

    public String addQuestion(Question question) {
        questionDao.save(question);
        return "success";
    }

    public String deleteQuestion(Question question){
        Question actualQuestion = questionDao.getReferenceById(question.getId());
        questionDao.delete(actualQuestion);
        return "successfully deleted";
    }

    public String deleteQuestionById(Integer Id){
        questionDao.deleteById(Id);
        return "Delete by ID successful";
    }

    public String replaceQuestion(Question question) {
        Question actualQuestion = questionDao.getReferenceById(question.getId());
        questionDao.save(actualQuestion);
        return "Replace completed";
    }

}
