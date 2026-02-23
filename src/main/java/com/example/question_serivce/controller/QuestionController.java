package com.example.question_serivce.controller;


import com.example.question_serivce.model.Question;
import com.example.question_serivce.service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/addQuestion")
    public ResponseEntity<String> addQuestion(@RequestBody Question quiz) {
        return questionService.addQuestion(quiz);
    }

    @GetMapping("/allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category){
        return questionService.getQuestionsByCategory(category);
    }

    @DeleteMapping("/delete/{id}")
    public String getQuestionsByCategory(@PathVariable int id){
        return questionService.deleteQuestionById(id);
    }


    // generate
    // getQestions (quizid)
    // calculate score
}
