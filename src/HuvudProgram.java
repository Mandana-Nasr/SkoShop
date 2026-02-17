import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class HuvudProgram {
    static void main() {

        Scanner scanner = new Scanner(System.in);
        AuthService authService = new AuthService();
        SkoService skoService = new SkoService();

        System.out.println("Välkommen till SkoButik!");
        System.out.print("Ange namn: ");
        String namn = scanner.nextLine();
        System.out.print("Ange lösenord: ");
        String lösenord = scanner.nextLine();

        // Autentisera användaren
        Kund kund = authService.authenticateUser(namn, lösenord);
        if (kund == null) {
            System.out.println("Fel användarnamn eller lösenord.");
            return;
        }

        System.out.println("Hej " + kund.getNamn() + "! Här är skor i lager:");

        // Hämta skor i lager
        List<Sko> skorILager = skoService.hämtaSkorILager();
        for (int i = 0; i < skorILager.size(); i++) {
            Sko s = skorILager.get(i);
            System.out.printf("%d: %s %s, Storlek %d, Pris %d, Färg %s\n",
                    i + 1, s.getMärke(), s.getSkoNamn(), s.getStorlek(), s.getPris(), s.getFärg());
        }

        System.out.print("Välj sko att lägga i beställning (nummer): ");
        int val = scanner.nextInt();
        if (val < 1 || val > skorILager.size()) {
            System.out.println("Ogiltigt val.");
            return;
        }

        Sko valdSko = skorILager.get(val - 1);

        // Anropa stored procedure AddToCart
        OrderService orderService = new OrderService();
        orderService.läggTillIOrder(kund.getKundID(), null, valdSko.getSkoID());

        System.out.println("Produkten har lagts till i din beställning!");

    }
}
