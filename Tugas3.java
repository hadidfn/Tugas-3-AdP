import java.util.Scanner;

public class Tugas3 {
    public static void main(String[] args) {
        
        long[] arrayGaji = {5000000, 6500000, 9500000};
        int[] arrayLembur = {30, 32, 34, 36, 38};
        
        Scanner input = new Scanner(System.in);
        int indexGaji = -1;
        int indexLembur = -1;
        int persenLembur = 0;
        
        System.out.println("    === GAJI KARYAWAN ===");
        
        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        String golongan = input.next().toUpperCase();
        
        System.out.print("Masukkan Total Jam Lembur : ");
        int jamLembur = input.nextInt();
        
        if (golongan.equals("A")) {
            indexGaji = 0;
        } else if (golongan.equals("B")) {
            indexGaji = 1;
        } else if (golongan.equals("C")) {
            indexGaji = 2;
        } else {
            System.out.println("Error: Golongan tidak valid! Harus A, B, atau C.");
            System.exit(0);
        }
        
        long gajiPokok = arrayGaji[indexGaji];
        
        if (jamLembur == 0) {
            persenLembur = 0;
        } else if (jamLembur == 1) {
            indexLembur = 0;
            persenLembur = arrayLembur[indexLembur];
        } else if (jamLembur == 2) {
            indexLembur = 1;
            persenLembur = arrayLembur[indexLembur];
        } else if (jamLembur == 3) {
            indexLembur = 2;
            persenLembur = arrayLembur[indexLembur];
        } else if (jamLembur == 4) {
            indexLembur = 3;
            persenLembur = arrayLembur[indexLembur];
        } else if (jamLembur >= 5) {
            indexLembur = 4;
            persenLembur = arrayLembur[indexLembur];
            System.exit(0);
        }
        
        long gajiLembur = (gajiPokok * persenLembur) / 100;
        long totalGaji = gajiPokok + gajiLembur;
        
        System.out.println("\n    === RINCIAN GAJI ===");
        System.out.println("Golongan                   : " + golongan);
        System.out.printf("Gaji Pokok                 : Rp %,d\n", gajiPokok);
        System.out.println("Jam Lembur                 : " + jamLembur + " Jam");
        System.out.println("Persentase tambahan Lembur : " + persenLembur + "%");
        System.out.printf("Gaji Lembur                : Rp %,d\n", gajiLembur);
        System.out.printf("Total Gaji                 : Rp %,d\n", totalGaji);
        
        input.close();
    }
}