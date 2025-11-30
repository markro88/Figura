public class Kolo extends Figura {
    // Pole specyficzne dla Koła
    private double promien;

    // Konstruktor
    public Kolo(String kolor, double promien) {
        // Wywołanie konstruktora klasy bazowej (Figura)
        super("Koło", kolor);
        this.promien = promien;
    }

    // Metoda obliczania pola (A = π * r^2)
    public double obliczPole() {
        return Math.PI * promien * promien;
    }

    // Metoda obliczania obwodu (P = 2 * π * r)
    public double obliczObwod() {
        return 2 * Math.PI * promien;
    }

    // Nadpisanie metody do wyświetlania pełnych informacji
    public void wyswietlPelneInfo() {
        System.out.println("--- KOŁO ---");
        super.wyswietlInfoBazowe(); // Wywołujemy metodę z klasy Rodzica
        System.out.println("Długość promienia: " + promien);
        System.out.printf("Pole: %.2f%n", obliczPole()); // Formatowanie do 2 miejsc po przecinku
        System.out.printf("Obwód: %.2f%n", obliczObwod());
    }
}