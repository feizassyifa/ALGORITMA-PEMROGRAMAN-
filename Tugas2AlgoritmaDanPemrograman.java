import java.util.Scanner;

public class Tugas2AlgoritmaDanPemrograman {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukan golongan (A/B/C): ");
        char golongan = input.next().toUpperCase().charAt(0);

        System.out.println("Masukan Jam Lembur (0-5): ");
        int jamLembur = input.nextInt();

        double gajiPokok = 0, gajiLembur = 0, totalGaji;

        // Menentukan gaji pokok berdasarkan golongan
        if (golongan == 'A') {
            gajiPokok = 5000000;
        } else if (golongan == 'B') {
            gajiPokok = 6500000;
        } else if (golongan == 'C') {
            gajiPokok = 9500000;
        } else {
            System.out.println("Golongan tidak valid");
            return;
        }

        // Menghitung gaji lembur
        if (jamLembur == 1) {
            gajiLembur = 0.30 * gajiPokok;
        } else if (jamLembur == 2) {
            gajiLembur = 0.32 * gajiPokok;
        } else if (jamLembur == 3) {
            gajiLembur = 0.34 * gajiPokok;
        } else if (jamLembur == 4) {
            gajiLembur = 0.36 * gajiPokok;
        } else if (jamLembur >= 5) {
            gajiLembur = 0.38 * gajiPokok;
        } else {
            gajiLembur = 0;
        }

        // Menghitung total penghasilan 
        totalGaji = gajiPokok + gajiLembur;

        // Output hasil 
        System.out.println("\n===== HASIL PERHITUNGAN");
        System.out.println("Golongan          : " + golongan);
        System.out.println("Gaji Pokok        : Rp " + gajiPokok);
        System.out.println("Gaji Lembur       :Rp " + gajiLembur);
        System.out.println("Total Penghasilan: Rp " + totalGaji);

        input.close();

    }
}
