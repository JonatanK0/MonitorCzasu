import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class MonitorCzasu {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);
        LocalDateTime czasStartu = null;
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String nazwaPliku = "sesje.txt";

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Rozpocznij nową sesję");
            System.out.println("2. Zakończ sesję");
            System.out.println("3. Pokaż historię sesji");
            System.out.println("4. Wyjdź");
            System.out.print("Wybierz opcję: ");

            String wybor = skaner.nextLine();

            try {
                switch (wybor) {
                    case "1":
                        if (czasStartu != null) {
                            throw new IllegalStateException("Sesja już trwa!");
                        }
                        czasStartu = LocalDateTime.now();
                        System.out.println("Sesja rozpoczęta: " + czasStartu.format(format));
                        break;

                    case "2":
                        if (czasStartu == null) {
                            throw new IllegalStateException("Nie rozpoczęto żadnej sesji!");
                        }

                        LocalDateTime czasKonca = LocalDateTime.now();
                        long minuty = Duration.between(czasStartu, czasKonca).toMinutes();

                        try (FileWriter fw = new FileWriter(nazwaPliku, true)) {
                            fw.write("[" + czasStartu.format(format) + "] Sesja trwała: " + minuty + " minut\n");
                        }

                        System.out.println("Sesja zakończona. Czas trwania: " + minuty + " minut");
                        czasStartu = null;
                        break;

                    case "3":
                        File plik = new File(nazwaPliku);
                        if (!plik.exists()) {
                            plik.createNewFile();
                            System.out.println("Brak zapisanych sesji.");
                            break;
                        }

                        try (BufferedReader br = new BufferedReader(new FileReader(plik))) {
                            String linia;
                            System.out.println("\n=== HISTORIA SESJI ===");
                            boolean puste = true;
                            while ((linia = br.readLine()) != null) {
                                System.out.println(linia);
                                puste = false;
                            }
                            if (puste) System.out.println("Brak zapisanych sesji.");
                        }
                        break;

                    case "4":
                        System.out.println("Zamykanie programu...");
                        return;

                    default:
                        System.out.println("Niepoprawny wybór.");
                }

            } catch (Exception e) {
                System.out.println("Błąd: " + e.getMessage());

            } finally {
                System.out.println("Operacja zakończona.");
            }
        }
    }
}