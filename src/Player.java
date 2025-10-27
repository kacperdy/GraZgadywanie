/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Kacper
 */
import java.io.*;

public class Player {
    private String nickname;
    private int bestScore;

    public Player(String nickname) {
        this.nickname = nickname;
        this.bestScore = loadScoreFromFile();
    }

    public String getNickname() {
        return nickname;
    }

    public int getBestScore() {
        return bestScore;
    }

    public void updateScore(int score) {
        if (score < bestScore || bestScore == 0) {
            bestScore = score;
            saveScoreToFile();
        }
    }

    private int loadScoreFromFile() {
        File file = new File(nickname + ".txt");
        if (!file.exists()) {
            return 0;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            return Integer.parseInt(br.readLine());
        } catch (Exception e) {
            return 0;
        }
    }

    private void saveScoreToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(nickname + ".txt"))) {
            pw.println(bestScore);
        } catch (IOException e) {
            System.out.println("Błąd zapisu!");
        }
    }
}

