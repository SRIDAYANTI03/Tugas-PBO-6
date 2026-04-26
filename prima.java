/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Sri Dayanti
 */
public class prima {
    public static void main(String[] args) {
        System.out.println("Bilangan Prima:");
        for (int i = 2; i <= 20; i++) {
            boolean prima = true;

            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    prima = false;
                    break;
                }
            }

            if (prima) {
                System.out.print(i + " ");
            }
        }

        System.out.println("\n\nBukan Prima:");
        for (int i = 2; i <= 20; i++) {
            boolean prima = true;

            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    prima = false;
                    break;
                }
            }

            if (!prima) {
                System.out.print(i + " ");
            }
        }
    }
}
