package ProdukDua;

public class Komik extends ProdukDua {

    int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Jumlah Halaman : " + jumlahHalaman);
    }
}
