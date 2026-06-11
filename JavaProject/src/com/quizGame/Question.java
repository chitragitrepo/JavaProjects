package com.quizGame;

public class Question {

    private int id;

    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", questions='" + questions + '\'' +
                ", otp1='" + otp1 + '\'' +
                ", otp2='" + otp2 + '\'' +
                ", otp3='" + otp3 + '\'' +
                ", otp4='" + otp4 + '\'' +
                ", answer='" + answer + '\'' +
                '}';
    }

    public Question(int id, String questions, String otp1, String otp2, String otp3, String otp4, String answer) {
        this.id = id;
        this.questions = questions;
        this.otp1 = otp1;
        this.otp2 = otp2;
        this.otp3 = otp3;
        this.otp4 = otp4;
        this.answer = answer;
    }

    private String questions;
    private String otp1;
    private String otp2;
    private String otp3;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getQuestions() {
        return questions;
    }

    public void setQuestions(String questions) {
        this.questions = questions;
    }

    public String getOtp1() {
        return otp1;
    }

    public void setOtp1(String otp1) {
        this.otp1 = otp1;
    }

    public String getOtp2() {
        return otp2;
    }

    public void setOtp2(String otp2) {
        this.otp2 = otp2;
    }

    public String getOtp3() {
        return otp3;
    }

    public void setOtp3(String otp3) {
        this.otp3 = otp3;
    }

    public String getOtp4() {
        return otp4;
    }

    public void setOtp4(String otp4) {
        this.otp4 = otp4;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    private String otp4;
    private String answer;
}
