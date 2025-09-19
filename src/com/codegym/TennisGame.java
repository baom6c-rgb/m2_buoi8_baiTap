package com.codegym;

public class TennisGame {

    public static String getScore(String player1Name, String player2Name, int player1Score, int player2Score) {
        String score;

        if (player1Score == player2Score) {
            score = getEqualScore(player1Score);
        } else if (player1Score >= 4 || player2Score >= 4) {
            score = getAdvantageOrWin(player1Score, player2Score);
        } else {
            score = getNormalScore(player1Score, player2Score);
        }

        return score;
    }

    private static String getEqualScore(int score) {
        switch (score) {
            case 0: return "Love-All";
            case 1: return "Fifteen-All";
            case 2: return "Thirty-All";
            default: return "Deuce"; // từ 3-3 trở lên là Deuce
        }
    }

    private static String getAdvantageOrWin(int player1Score, int player2Score) {
        int minusResult = player1Score - player2Score;
        if (minusResult == 1) return "Advantage player1";
        else if (minusResult == -1) return "Advantage player2";
        else if (minusResult >= 2) return "Win for player1";
        else return "Win for player2";
    }

    private static String getNormalScore(int player1Score, int player2Score) {
        return getScoreName(player1Score) + "-" + getScoreName(player2Score);
    }

    private static String getScoreName(int score) {
        switch (score) {
            case 0: return "Love";
            case 1: return "Fifteen";
            case 2: return "Thirty";
            case 3: return "Forty";
            default: return "Unknown"; // không xảy ra trong luật tennis
        }
    }
}
