/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Kacper
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj nick: ");
        String nickname = scanner.nextLine();

        Player player = new Player(nickname);

        if (player.getBestScore() > 0) {
            System.out.println("Witaj ponownie! Twój najlepszy wynik: " + player.getBestScore());
        } else {
            System.out.println("Witaj po raz pierwszy!");
        }

        int score = Game.play();

        player.updateScore(score);

        System.out.println("Najlepszy wynik zapisany: " + player.getBestScore());
    }
}
