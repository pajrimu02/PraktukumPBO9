package Produk;

public class Main {
    public static void main(String[] args) {

        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Game game = new Game("Mobile Legends", "Moonton");

        System.out.println("DATA KOMIK ");
        komik.getInfoProduk();

        System.out.println("\nDATA GAME ");
        game.getInfoProduk();
    }
}
