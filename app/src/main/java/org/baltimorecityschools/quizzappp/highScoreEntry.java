package org.baltimorecityschools.quizzappp;

public class highScoreEntry {

    private  String nameLeader;
    private int score;



    public highScoreEntry(){

        nameLeader = "unknown";
        score = 0;
    }

    public highScoreEntry(String newnameLeader,int newscore){

        nameLeader = newnameLeader;
        score = newscore;

    }



    public int getScore() {
        return score;
    }

    public String getNameLeader() {
        return nameLeader;
    }



//    getter






//    Setter

    public void setNameLeader(String nameLeader) {
        this.nameLeader = nameLeader;
    }

    public void setScore(int score) {

        this.score = score;
    }


    @Override
    public String toString() {
        return "highScoreEntry{" +
                "nameLeader='" + nameLeader + '\'' +
                ", score=" + score +
                '}';
    }
}
