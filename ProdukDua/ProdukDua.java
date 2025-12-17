package ProdukDua;

public class ProdukDua {
    String judul, penulis;

    public ProdukDua(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    void getInfoProduk() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}
