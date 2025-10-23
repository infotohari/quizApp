package com.infotohari.quizApp.Service;

import com.infotohari.quizApp.Model.Question;
import com.infotohari.quizApp.Model.QuestionWrapper;
import com.infotohari.quizApp.Model.Quiz;
import com.infotohari.quizApp.Model.Response;
import com.infotohari.quizApp.Repository.QuestionDao;
import com.infotohari.quizApp.Repository.QuizDao;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    private final QuestionDao questionDao;
    private final QuizDao quizDao;

    QuizService(QuizDao quizDao, QuestionDao questionDao){
        this.quizDao = quizDao;
        this.questionDao = questionDao;
    }

    public ResponseEntity<String> createQuiz(String category, Integer numQ, String title) {
        List<Question> questions = questionDao.findRandomQuestionsByCategory(category, numQ, title);
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);

        return new ResponseEntity<>("Quiz created successfully", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id){
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Question> questionsFromTable = quiz.get().getQuestions();

        List<QuestionWrapper> questionsForUser = new ArrayList<>();

        for (Question q : questionsFromTable){
            QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
            questionsForUser.add(qw);
        }

        return new ResponseEntity<>(questionsForUser, HttpStatus.OK);

    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> response) {
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Question> questions = quiz.get().getQuestions();
        Integer score = 0;
        Integer i = 0;

        for(Response r : response){
            if(r.getResponse().equals(questions.get(i).getRightAnswer())){
                score ++;
            }
            i ++;
        }

        return new ResponseEntity<Integer>(score, HttpStatus.OK);
    }
}
