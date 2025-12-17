 
package VolumeKubus;

 
public class Main {
    public static void main(String[] args) {
        Kubus K = new Kubus(7);
        
        System.out.println("Sisi kubus : "+ K.getSisi());
        System.out.println("volume kubus : "+K.volume());
    }
}
