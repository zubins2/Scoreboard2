public class Scoreboard {

    private String team1;
    private String team2;
    private int score1;
    private int score2;
    private String active;
    private int countActive;

    public Scoreboard(String t1, String t2) {
       team1 = t1;
       team2 = t2;
       countActive = 0;
       active = team1;
   }

   public void recordPlay(int score) {
        if (score == 0)
        {
            countActive++;
            if (countActive % 2 ==0 ) active = team1;
            else active = team2;
        }
        else
        {
            if (countActive % 2 == 0) score1+=score;
            else score2+=score;
        }
   }

   public String getScore(){
        return score1 + "-" + score2 + "-" + active;
   }

}
