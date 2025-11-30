public class TestFigur {
    public static void main(String[] args) {

        // Tworzenie obiektów
        Kwadrat kwadrat1 = new Kwadrat("Czerwony", 5.0);
        Kolo kolo1 = new Kolo("Niebieski", 3.0);

        // 1. Wyświetlenie informacji o Kwadracie
        kwadrat1.wyswietlPelneInfo();

        System.out.println("\n----------------------------");

        // 2. Wyświetlenie informacji o Kole
        kolo1.wyswietlPelneInfo();

        // 3. Sprawdzenie dostępu do pól dziedziczonych za pomocą Gettera
        System.out.println("\nSprawdzenie dziedziczenia: Kwadrat jest koloru " + kwadrat1.getKolor());
    }
}