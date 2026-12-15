package org.baltimorecityschools.quizzappp;

import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.annotation.NonNull;

public class Question {
    private String qPrompt;
    private boolean correctAns;
    private int music;



    public Question(){
        qPrompt = "unknown";
        correctAns = false;
        music = R.raw.fur_elise;
    }


    public Question (String newqPrompt, boolean newcorrectAns, int newmusic){
        qPrompt = newqPrompt;
        correctAns = newcorrectAns;
        music = newmusic;
    }

    public int getMusic() {
        return music;
    }

    public String getqPrompt() {
        return qPrompt;
    }

    public boolean getcorrectAns() {
        return correctAns;
    }








    public void setqPrompt(String newqPrompt){
        qPrompt = newqPrompt;
    }

    public void setCorrectAns(boolean newcorrectAns){
        correctAns = newcorrectAns;
    }

    public void setMusic(int music) {
        this.music = music;
    }

    @Override
    public String toString() {
        return "Question{" +
                "qPrompt='" + qPrompt + '\'' +
                ", correctAns=" + correctAns +
                ", music=" + music +
                '}';
    }
}
