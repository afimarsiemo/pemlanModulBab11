import java.util.Arrays;

public class Nomor1 {

    public static void main(String[] args) {

        int[] tinggiA = {168,170,165,168,172,170,169,165,171,166};
        int[] beratA = {50,60,56,55,60,70,66,56,72,56};

        int[] tinggiB = {170,167,165,166,168,175,172,171,168,169};
        int[] beratB = {66,60,59,58,58,71,68,68,65,60};

        Arrays.sort(tinggiA);
        Arrays.sort(tinggiB);

        System.out.println("1a. Tinggi Badan Ascending");

         System.out.println("=========================================");
        System.out.println("           IDENTITAS MAHASISWA           ");
        System.out.println("=========================================");
        System.out.println("Nama    : Afimarsiemo Abdhira Mahdi");
        System.out.println("NIM     : 255150707111002");
        System.out.println("Kelas   : TI-A");
        System.out.println("=========================================");
        System.out.println();

        System.out.println("Tim A : " + Arrays.toString(tinggiA));
        System.out.println("Tim B : " + Arrays.toString(tinggiB));

        System.out.println("\n1a. Tinggi Badan Descending");

        System.out.print("Tim A : ");
        for(int i = tinggiA.length-1; i >= 0; i--){
            System.out.print(tinggiA[i] + " ");
        }

        System.out.print("\nTim B : ");
        for(int i = tinggiB.length-1; i >= 0; i--){
            System.out.print(tinggiB[i] + " ");
        }



        Arrays.sort(beratA);
        Arrays.sort(beratB);

        System.out.println("\n\n1b. Berat Badan Ascending");

        System.out.println("Tim A : " + Arrays.toString(beratA));
        System.out.println("Tim B : " + Arrays.toString(beratB));

        System.out.println("\n1b. Berat Badan Descending");


        System.out.print("Tim A : ");
        for(int i = beratA.length-1; i >= 0; i--){
            System.out.print(beratA[i] + " ");
        }

        System.out.print("\nTim B : ");
        for(int i = beratB.length-1; i >= 0; i--){
            System.out.print(beratB[i] + " ");
        }


        System.out.println("\n\n1c. Maksimum dan Minimum");

        System.out.println("Tinggi Maksimum Tim A : " + tinggiA[tinggiA.length-1]);
        System.out.println("Tinggi Minimum Tim A : " + tinggiA[0]);

        System.out.println("Berat Maksimum Tim A : " + beratA[beratA.length-1]);
        System.out.println("Berat Minimum Tim A : " + beratA[0]);

        System.out.println("Tinggi Maksimum Tim B : " + tinggiB[tinggiB.length-1]);
        System.out.println("Tinggi Minimum Tim B : " + tinggiB[0]);

        System.out.println("Berat Maksimum Tim B : " + beratB[beratB.length-1]);
        System.out.println("Berat Minimum Tim B : " + beratB[0]);




        int[] timC = Arrays.copyOf(tinggiB, tinggiB.length);


        System.out.println("\n1d. Data Tim C");
        System.out.println(Arrays.toString(timC));
    }
}