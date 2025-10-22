package es.upm.etsisi.poo.kataGameScoring;

public class TennisGameScoring {

    private boolean deuce;
    private int set;


    public TennisGameScoring() {
    }
    // static StreamTestCase nombre


    //@methodSource( "nombre")
    public String transformScoreToText(int playerOneScore, int playerTwoScore) {
        StringBuilder sb = new StringBuilder();
        int advantaged = advantaged(playerOneScore, playerTwoScore);
        int winner = winner(playerOneScore, playerTwoScore);
        if (advantaged != -1 || winner != -1) {
            if (winner != -1) {
                sb.append("player ");
                sb.append(winner);
                sb.append(" wins");
            } else {
                sb.append("Advantage player ");
                sb.append(advantaged);
            }
        } else {
            sb.append(translate(playerOneScore));
            sb.append("-");
            sb.append(translate(playerTwoScore));
            if (sb.toString().equals("Forty-Forty")) {
                sb = new StringBuilder();
                sb.append("Deuce");
            }
        }


        return sb.toString();
    }

    public String translate(int score) {
        String resul;
        switch (score) {
            case 0:
                resul = "Love";
                break;
            case 1:
                resul = "Fifteen";
                break;
            case 2:
                resul = "Thirty";
                break;
            default:
                resul = "Forty";
                break;
        }
        return resul;
    }

    public int advantaged(int playerOneScore, int playerTwoScore) {
        int resul = -1;
        if (playerOneScore > playerTwoScore && playerOneScore > 3)
            resul = 1;
        else {
            if (playerTwoScore > playerOneScore && playerTwoScore > 3)
                resul = 2;
        }
        return resul;
    }

    public int winner(int playerOneScore, int playerTwoScore) {
        int resul = -1;
        if (playerTwoScore < 3) {
            if (playerOneScore > 3)
                resul = 1;
        } else {
            if (playerOneScore < 3 || playerTwoScore > playerOneScore + 1)
                resul = 2;
            else {
                if (playerOneScore > playerTwoScore + 1)
                    resul = 1;
            }
        }
        return resul;
    }


}
