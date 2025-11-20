public class Main {

    public static void main(String[] args) {

        String info;

        Scoreboard game = new Scoreboard("Red", "Blue");
        game.recordPlay(1);
        game.recordPlay(0);
        game.recordPlay(3);
        game.recordPlay(1);
        game.recordPlay(0);
        game.recordPlay(0);
        game.recordPlay(4);
        game.recordPlay(0);

        Scoreboard match = new Scoreboard("Lions", "Tigers");
        info = match.getScore();

        System.out.println(info);

        info = game.getScore();

        System.out.println(info);
    }


}
