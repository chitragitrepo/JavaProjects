package com.quizGame;

import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];
    String[] selection = new String[5];

    public QuestionService()
    {
        questions[0] = new Question(1,"What is java", "food","game","Programming language", "C language", "Programming language");
        questions[1] = new Question(2,"what is the size of int", "2","6","4", "8", "4");
        questions[2] = new Question(3,"what is the size of double", "2","6","4", "8", "8");
        questions[3] = new Question(4,"what is the size of char", "2","6","4", "8", "2");
        questions[4] = new Question(5,"what is the size of boolean", "1","6","4", "8", "1");
    }
    public void displayQuestions()
    {
        // I'm trying to print all the values or the question that I have created
        for(Question que : questions){
            System.out.println(que);
        }
    }

    public void playQuiz()
    {
        int i =0;
        for(Question que : questions){
            System.out.println("Question no : "+que.getId());
            System.out.println(que.getQuestions());
            System.out.println(que.getOtp1());
            System.out.println(que.getOtp2());
            System.out.println(que.getOtp3());
            System.out.println(que.getOtp4());
// taking the input that is the answer from the user for the question
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
            i++;

        }
        for(String s : selection){
            System.out.println(s);
        }
    }
    public void printScore(){
        int score = 0;
        for (int i =0; i<questions.length; i++){
            Question q = questions[i];
            String actualAnswer = q.getAnswer();
            String userAnswer = selection[i];

            if(actualAnswer.equals(userAnswer)){
                score++;
            }
        }
        System.out.println("Your score is : "+score);
    }


}

