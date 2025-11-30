public class Figura {
    // Pola prywatne (hermetyzacja)
    private String nazwa;
    private String kolor;

    // Konstruktor do ustawienia pól wspólnych
    public Figura(String nazwa, String kolor) {
        this.nazwa = nazwa;
        this.kolor = kolor;
    }

    // Metoda do wyświetlania informacji dziedziczonych
    public void wyswietlInfoBazowe() {
        System.out.println("Nazwa: " + nazwa + ", Kolor: " + kolor);
    }

    // Proste Gettery do odczytu pól
    public String getNazwa() {
        return nazwa;
    }

    public String getKolor() {
        return kolor;
    }
}