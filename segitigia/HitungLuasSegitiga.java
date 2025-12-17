 
package segitigia;
 
public class HitungLuasSegitiga extends LuasSegitiga {
    HitungLuasSegitiga(double a, double t) {
        alas = a;
        tinggi = t;
    }

    void tampil() {
        System.out.println("Luas Segitiga = " + luas());
    }
}