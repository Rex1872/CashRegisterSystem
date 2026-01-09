import java.lang.foreign.Arena;
import java.util.Scanner;
import java.util.ArrayList;

public class CashRegisterSystem {
    Scanner userInput = new Scanner(System.in);
    ArrayList<Product> basket = new ArrayList<>();

    public void run() {
        int choice;
        do {
            printMenu();
            choice = getChoice();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    removeProduct();
                    break;
                case 3:
                    printAllInformations();
                    break;
                case 4:
                    clearBasket();
                    break;
                case 5:
                    payment();
                    break;
                case 6:
                    System.out.println("Das Programm wird beendet...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Bitte gib eine Zahl von 1 bis 6 ein.");
                    break;
            }
        } while (choice != 6);
    }

    public int getChoice() {
        System.out.println("Was möchtest du ausführen?");
        int choice = userInput.nextInt();
        userInput.nextLine();
        return choice;
    }

    public void printMenu() {
        System.out.println("======== Cash Register System ========");
        System.out.println("[1] Produkt(e) eingeben");
        System.out.println("[2] Produkt(e) entfernen");
        System.out.println("[3] Warenkorb ansehen");
        System.out.println("[4] Warenkorb entleeren");
        System.out.println("[5] Bezahlen");
        System.out.println("[6] Kassensystem beenden");
        System.out.println("======================================");
        System.out.println("================ v1.0 ================");
        System.out.println("======================================");
    }

    public void addProduct() {
        System.out.println("======== Produkt(e) hinzufügen ========");

        System.out.println("Bitte gib den Namen vom Produkt ein: ");
        String nameProdukt = userInput.nextLine();

        System.out.println("Bitte gib den Preis vom Produkt ein: ");
        double priceProduct = userInput.nextDouble();

        System.out.println("Bitte gib die Anzahl an: ");
        int quantityProduct = userInput.nextInt();

        System.out.println("=======================================");

        Product product = new Product(nameProdukt, priceProduct, quantityProduct);
        basket.add(product);

        System.out.println("Das Produkt wurde erfolgreich dem Warenkorb hinzugefügt.");

        System.out.println("=======================================");
    }


    public void removeProduct() {
        System.out.println("======== Produkt(e) entfernen ========");
        System.out.println("Bitte nenne den Namen, dass du entfernen möchtest");
        String productRemoveName = userInput.nextLine();

        System.out.println("=======================================");

        for (int i = 0; i < basket.size(); i++) {
            if (basket.get(i).getName().equals(productRemoveName)) {
                basket.remove(i);
                System.out.println("Produkt " + productRemoveName + " wurde erfolgreich entfernt");
                return; // return Wert, um früher aus der Schleife auszusteigen. => Spart Zeit
            }
        }
        System.out.println("Es wurde kein Produkt mit dem Namen " + productRemoveName + " gefunden.");
    }

    public void printAllInformations() {
        System.out.println("======== Produkte von allen Informationen ========");
        for (int i = 0; i < basket.size(); i++) {
            System.out.println("Name vom Produkt: " + basket.get(i).getName() +
                    " | Preis: " + basket.get(i).getPrice() + " €" +
                    " | Anzahl: " + basket.get(i).getQuantity());
        }
        System.out.println("==================================================");
        System.out.println("Gesamtpreis der Produkte im Warenkorb beträgt: " + gesamtsummeBerechnen() + " €");
        System.out.println("==================================================");
    }

    public void clearBasket() {
        if (!basket.isEmpty()) {
            basket.clear();
            System.out.println("Der Warenkorb wurde komplett geleert.");
        } else {
            System.out.println("Der Warenkorb ist bereits leer und kann nicht geleert werden.");
        }
    }

    public void payment() {
        double summe = 0;
        System.out.println("======== Bezahl-Vorgang ========");
        for (int j = 0; j < basket.size(); j++) {
            summe += basket.get(j).getPrice() * basket.get(j).getQuantity();
        }
        System.out.println("==================================================");
        System.out.println("Gesamtpreis der Produkte im Warenkorb beträgt: " + summe + " €");
        System.out.println("==================================================");

        System.out.println("Bitte gib den Betrag ein, den dir der Kunde gegeben hat: ");
        double amountGiven = userInput.nextDouble();

        System.out.println("==================================================");
        System.out.println("Berechne den Betrag vom Rückgeld...");
        System.out.println("==================================================");

        double rueckgeldMenge;

        rueckgeldMenge = amountGiven - gesamtsummeBerechnen();

        if (rueckgeldMenge < 0) {
            System.out.println("[Error] Leider reichen " + amountGiven + " nicht aus. Es fehlen " + rueckgeldMenge + " €");
        } else if (rueckgeldMenge == 0) {
            System.out.println("Der Betrag wurde genau gegeben, kein Rückgeld benötigt!");
        } else if (rueckgeldMenge > 0) {
            System.out.println("Du hast insgesamt " + amountGiven + " € bekommen. Du musst nun " + rueckgeldMenge + " € zurückgeben.");
            // Hier kann ich ggf. noch eine Option implementieren, die die optimale Anzahl an Scheinen / Münzen ausgibt
            // oder aber auch die restliche Menge an Geld in Euro, welche noch in der Kasse vorhanden sind.
            // Alles Ideen für die Zukunft.
        }
    }

    // Notiz an mich: Die private Methods verbessern und im Format einfach überarbeiten ig

    private double gesamtsummeBerechnen() {
        double sum = 0;
        for (int j = 0; j < basket.size(); j++) {
            sum += basket.get(j).getPrice() * basket.get(j).getQuantity();
        }
        return sum;
    }
}
