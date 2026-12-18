package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Modele;

public class Question {
    private int question;
    private int[] reponses;

    public Question(int question, int[] reponses) {
        this.question = question;
        this.reponses = reponses;
    }

    public int getQuestion() {
        return question;
    }

    public int[] getReponses() {
        return reponses;
    }
}
