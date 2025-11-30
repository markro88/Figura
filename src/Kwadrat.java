public class Kwadrat extends Figura {
    // Pole specyficzne dla Kwadratu
    private double bok;

    // Konstruktor
    // Musi przyjąć wszystkie parametry (bazowe i specyficzne)
    public Kwadrat(String kolor, double bok) {
        // Wywołanie konstruktora klasy bazowej (Figura)
        // Musi być to pierwsza linia w konstruktorze podklasy!
        super("Kwadrat", kolor);
        this.bok = bok;
    }

    // Metoda obliczania pola (A = a^2)
    public double obliczPole() {
        return bok * bok;
    }

    // Metoda obliczania obwodu (P = 4 * a)
    public double obliczObwod() {
        return 4 * bok;
    }

    // Nadpisanie metody do wyświetlania pełnych informacji
    public void wyswietlPelneInfo() {
        System.out.println("--- KWADRAT ---");
        super.wyswietlInfoBazowe(); // Wywołujemy metodę z klasy Rodzica
        System.out.println("Długość boku: " + bok);
        System.out.println("Pole: " + obliczPole());
        System.out.println("Obwód: " + obliczObwod());
    }
}