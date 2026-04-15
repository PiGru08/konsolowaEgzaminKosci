import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);
                Kosc k1 = new Kosc();
                System.out.println("Pierwsza kość:");
                wyswietlInformacje(k1);
                System.out.print("Podaj wartość kości (1-6): ");
                int wartosc = scanner.nextInt();
                Kosc k2 = new Kosc(wartosc);
                System.out.println("Druga kość:");
                wyswietlInformacje(k2);

                scanner.close();
            }
            public static void wyswietlInformacje(Kosc k) {
                System.out.println("Liczba instancji: " + Kosc.liczbaInstancji);
                System.out.println("Liczba oczek (liczbowo): " + k.liczbaOczek);
                System.out.println("Liczba oczek (słownie): " + k.pobierzSlownie());
                System.out.println("Plik obrazu: " + k.obrazy[k.idObrazku]);
            }
        }

