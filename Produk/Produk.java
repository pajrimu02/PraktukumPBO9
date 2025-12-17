 
package Produk;

 
public class Produk {
    String judul, penulis;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    void getInfoProduk() {
        System.out.println("Judul : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}




