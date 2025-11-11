package st_lr7.main;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.stream.IntStream;

public class SimpleTask {

    private int countBinaryZeros(int number) {
        String binaryString = Integer.toBinaryString(number);
        long zeroCount = binaryString.chars()
                .filter(ch -> ch == '0')
                .count();
        return (int) zeroCount;
    }

    private boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        return IntStream.rangeClosed(2, (int) Math.sqrt(number))
                .noneMatch(divisor -> number % divisor == 0);
    }

    public int findPrimeWithMaxZeros(int n) {

        return IntStream.rangeClosed(2, n)
                .filter(this::isPrime)
                .reduce((prime1, prime2) -> {
                    int zeros1 = countBinaryZeros(prime1);
                    int zeros2 = countBinaryZeros(prime2);

                    if (zeros1 > zeros2) {
                        return prime1;
                    } else if (zeros2 > zeros1) {
                        return prime2;
                    } else {
                        return Math.min(prime1, prime2);
                    }
                })
                .orElse(0);
    }

    public static void main(String[] args) {

        int n;
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                try {
                    System.out.print("Введіть верхню межу 'n' (число >= 2): ");
                    n = scanner.nextInt();

                    if (n >= 2) {
                        break;
                    } else {
                        System.out.println("Помилка: 'n' має бути 2 або більше. Спробуйте ще раз.");
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Помилка: Введено не число. Спробуйте ще раз.");
                    scanner.next();
                }
            }
        }

        SimpleTask task = new SimpleTask();
        int result = task.findPrimeWithMaxZeros(n);

        System.out.println("---");
        System.out.println("Пошук простих чисел до n = " + n);
        System.out.println("---");

        IntStream.rangeClosed(2, n)
                .filter(task::isPrime)
                .forEach(p -> System.out.println(
                        "Число: " + p +
                                "\t Двійкове: " + Integer.toBinaryString(p) +
                                "\t Нулів: " + task.countBinaryZeros(p)
                ));

        System.out.println("---");
        if (result == 0) {
            System.out.println("Простих чисел в діапазоні не знайдено.");
        } else {
            System.out.println("Знайдене просте число, що відповідає умові завдання: " + result);
            System.out.println("Двійкова форма: " + Integer.toBinaryString(result));
            System.out.println("Кількість нулів: " + task.countBinaryZeros(result));
        }
    }
}