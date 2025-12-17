package ProdukDua;

public class game extends ProdukDua {

    int waktuMain;

    public game(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Waktu Main : " + waktuMain + " jam");
    }
}
