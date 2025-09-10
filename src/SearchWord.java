import java.util.Scanner;

public class SearchWord {

    public static void main(String[] args) {
        // Vytvoření objektu Scanner pro čtení vstupu od uživatele
        Scanner scanner = new Scanner(System.in);

        // Požádání uživatele o zadání textu
        System.out.print("Zadejte text: ");
        String text = scanner.nextLine();

        // Požádání uživatele o zadání slova, které má být nalezeno
        System.out.print("Zadejte slovo, které se má najít: ");
        String slovo = scanner.nextLine();

        // Volání metody pro nalezení slova a získání indexu
        int indexNalezeni = najdiSlovo(text, slovo);

        // Výpis výsledku
        if (indexNalezeni != -1) {
            System.out.println("Slovo '" + slovo + "' bylo nalezeno na indexu: " + indexNalezeni);
        } else {
            System.out.println("Slovo '" + slovo + "' nebylo nalezeno v textu.");
        }

        // Uzavření objektu Scanner
        scanner.close();
    }

    /**
     * Tato metoda hledá slovo v textu porovnáváním znak po znaku a vrací index,
     * kde shoda začíná.
     *
     * @param text  Text, ve kterém se má hledat.
     * @param slovo Slovo, které se má najít.
     * @return Vrací index, kde bylo slovo nalezeno, nebo -1, pokud nebylo nalezeno.
     */
    public static int najdiSlovo(String text, String slovo) {
        int delkaTextu = text.length();
        int delkaSlova = slovo.length();

        // Pokud je slovo delší než text, nemůže být nalezeno
        if (delkaSlova > delkaTextu) {
            return -1; // -1 značí, že slovo nebylo nalezeno
        }

        // Smyčka, která prochází text
        for (int i = 0; i <= delkaTextu - delkaSlova; i++) {
            // Předpoklad, že shoda byla nalezena
            boolean shoda = true;

            // Vnitřní smyčka pro porovnávání znaků
            for (int j = 0; j < delkaSlova; j++) {
                // Porovnání znaku z textu se znakem ze slova
                if (text.charAt(i + j) != slovo.charAt(j)) {
                    // Pokud se znaky nerovnají, shoda je false a vnitřní smyčka se přeruší
                    shoda = false;
                    break;
                }
            }

            // Pokud je shoda stále true, slovo bylo nalezeno
            if (shoda) {
                return i; // Vrací počáteční index nalezeného slova
            }
        }

        // Slovo nebylo nalezeno v celém textu
        return -1;
    }
}