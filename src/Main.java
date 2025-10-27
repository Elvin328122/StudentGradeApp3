/**
 * Program Tugas 3 - Implementasi Git dan Branch
 * Mata Kuliah: Pemrograman Lanjut - Modul 3
 * Tujuan: Menambahkan fitur baru (predikat) serta dokumentasi JavaDoc dan README.md
 */

import java.util.Scanner;

public class Main {



    /**
     * Metode utama program.
     * Program ini menghitung nilai akhir mahasiswa, menentukan kelulusan,
     * mengonversi nilai ke huruf, dan memberikan predikat kinerja.
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = input.nextLine();

        System.out.print("Masukkan nilai ujian akhir (0-100): ");
        int nilai = input.nextInt();

        String hasil = cekKelulusan(nilai);
        String huruf = konversiHuruf(nilai);
        String predikat = tentukanPredikat(nilai);

        System.out.println("\n=== HASIL NILAI MAHASISWA ===");
        System.out.println("Nama        : " + nama);
        System.out.println("Nilai Angka : " + nilai);
        System.out.println("Huruf Mutu  : " + huruf);
        System.out.println("Status      : " + hasil);
        System.out.println("Predikat    : " + predikat);
    }

    /**
     * Mengonversi nilai angka menjadi huruf mutu.
     * @param nilai nilai ujian akhir
     * @return huruf mutu (A, B, C, D, E)
     */
    public static String konversiHuruf(int nilai) {
        if (nilai >= 85) return "A";
        else if (nilai >= 70) return "B";
        else if (nilai >= 60) return "C";
        else if (nilai >= 50) return "D";
        else return "E";
    }

    /**
     * Mengecek kelulusan berdasarkan nilai.
     * @param nilai nilai ujian akhir
     * @return "Lulus" jika nilai >= 60, selain itu "Tidak Lulus"
     */
    public static String cekKelulusan(int nilai) {
        if (nilai >= 60) {
            return "Lulus";
        } else {
            return "Tidak Lulus";
        }
    }

    /**
     * Menentukan predikat berdasarkan nilai angka.
     * @param nilai nilai ujian akhir
     * @return predikat seperti "Sangat Baik", "Baik", dll.
     */
    public static String tentukanPredikat(int nilai) {
        if (nilai >= 90) return "Sangat Baik";
        else if (nilai >= 80) return "Baik";
        else if (nilai >= 70) return "Cukup";
        else if (nilai >= 60) return "Kurang";
        else return "Sangat Kurang";
    }
}
