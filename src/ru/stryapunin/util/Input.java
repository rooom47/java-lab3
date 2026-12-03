package ru.stryapunin.util;

import java.util.Scanner;

public class Input {
    private Scanner scanner;

    public Input() {
        scanner = new Scanner(System.in);
    }

    // спрашиваем, пока не введут нормальное число
    public int readInt(String message) {
        while (true) {
            System.out.print(message);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести целое число. Попробуйте ещё раз.");
            }
        }
    }

    public int readIntInRange(String message, int min, int max) {
        while (true) {
            int number = readInt(message);
            if (number >= min && number <= max) {
                return number;
            }
            System.out.println("Ошибка: число должно быть от " + min + " до " + max + ".");
        }
    }

    public double readDouble(String message) {
        while (true) {
            System.out.print(message);
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести число (например 2.5). Попробуйте ещё раз.");
            }
        }
    }

    public String readString(String message) {
        while (true) {
            System.out.print(message);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Ошибка: строка не должна быть пустой.");
        }
    }

    @Override
    public String toString() {
        return "Input: чтение данных с клавиатуры";
    }
}
