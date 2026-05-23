import java.util.ArrayList;
import java.util.Collections;

public class Nomor2 {

    public static void main(String[] args) {

        ArrayList<Integer> tinggiA = new ArrayList<>();
        ArrayList<Integer> tinggiB = new ArrayList<>();
        ArrayList<Integer> beratA = new ArrayList<>();

        Collections.addAll(tinggiA,
                168,170,165,168,172,170,169,165,171,166);

        Collections.addAll(tinggiB,
                170,167,165,166,168,175,172,171,168,169);

        Collections.addAll(beratA,
                50,60,56,55,60,70,66,56,72,56);



        int jumlah168 = Collections.frequency(tinggiB, 168);
        int jumlah160 = Collections.frequency(tinggiB, 160);

        System.out.println("=========================================");
        System.out.println("           IDENTITAS MAHASISWA           ");
        System.out.println("=========================================");
        System.out.println("Nama    : Afimarsiemo Abdhira Mahdi");
        System.out.println("NIM     : 255150707111002");
        System.out.println("Kelas   : TI-A");
        System.out.println("=========================================");
        System.out.println();

        System.out.println("2b. Jumlah Tinggi Tim B");
        System.out.println("Tinggi 168 : " + jumlah168);
        System.out.println("Tinggi 160 : " + jumlah160);



        int jumlah56 = Collections.frequency(beratA, 56);
        int jumlah53 = Collections.frequency(beratA, 53);

        System.out.println("\n2c. Jumlah Berat Tim A");
        System.out.println("Berat 56 : " + jumlah56);
        System.out.println("Berat 53 : " + jumlah53);

        boolean samaTinggi = false;

        for(Integer data : tinggiA){
            if(tinggiB.contains(data)){
                samaTinggi = true;
                break;
            }
        }

        System.out.println("\n2d. Data Sama");
        System.out.println("Ada tinggi yang sama : " + samaTinggi);
    }
}