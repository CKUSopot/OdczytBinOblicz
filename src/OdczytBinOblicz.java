import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * 7. Napisz program, który odczyta wszystkie liczby z pliku "temperatury.bin" i obliczy ich średnią
 * arytmetyczną.
 */

public class OdczytBinOblicz {
    public static void main(String[] args) {
        File plik = new File("temperatury.bin");

        if (plik.exists()) {
            plik.delete();
        }

        Scanner scanner = new Scanner(System.in);
        int liczbaDni = 0;

        while (liczbaDni <= 0) {
            try {
                System.out.print("Podaj liczbę dni: ");
                liczbaDni = scanner.nextInt();

                if (liczbaDni <= 0) {
                    System.out.println("Liczba dni musi być większa od zera.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Błąd: wpisz poprawną liczbę całkowitą.");
                scanner.next();
            }
        }

        try (DataOutputStream bin = new DataOutputStream(new FileOutputStream(plik, true))) {
            for (int dni = 1; dni <= liczbaDni; dni++) {
                while (true) {
                    try {
                        System.out.print("Podaj pomiar temperatury dnia " + dni + ": ");
                        double temp = scanner.nextDouble();
                        if (temp <= -50 || temp >= 50) {
                            dni--;
                            break;
                        }
                        bin.writeDouble(temp);
                        System.out.println("Liczba " + dni + " została zapisana w formacie binarnym.");
                        break;
                    } catch (InputMismatchException e) {
                        System.out.println("Błąd: wpisz poprawną liczbę!");
                        scanner.next();
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Błąd zapisu liczby: " + e.getMessage());
        }

        double suma = 0;
        int licznik = 0;

        try (DataInputStream odczyt = new DataInputStream(new FileInputStream(plik))) {
            while (true) {
                try {
                    suma += odczyt.readDouble();
                    licznik++;
                } catch (EOFException e) {
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Błąd odczytu: " + e.getMessage());
        }
        System.out.println();
        if (licznik > 0) {
            System.out.println("Średnia arytmetyczna: " + (suma / licznik));
        } else {
            System.out.println("Brak danych.");
        }
        scanner.close();
    }
}
