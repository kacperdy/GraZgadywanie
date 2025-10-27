/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Kacper
 */
import java.util.Random;
import java.util.Scanner;

public class Game {
    public static int play() {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        
        int number = random.nextInt(101);
        int attempts = 0;
        int guess;

        System.out.println("Zgadnij liczbę od 0 do 100!");

        do {
            System.out.print("Podaj liczbę: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess > number) {
                System.out.println("Za dużo!");
            } else if (guess < number) {
                System.out.println("Za mało!");
            }
        } while (guess != number);

        System.out.println("Brawo! Odgadłeś w " + attempts + " próbach!");
        return attempts;
    }
}

