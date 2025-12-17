package ProdukDua;

public class Main {
    public static void main(String[] args) {

        Komik komik = new Komik("One Piece", "Eiichiro Oda", 200);
        game game = new game("Mobile Legends", "Moonton", 5);

        System.out.println("DATA KOMIK");
        komik.getInfoProduk();

        System.out.println("\nDATA GAME ");
        game.getInfoProduk();
    }
}
