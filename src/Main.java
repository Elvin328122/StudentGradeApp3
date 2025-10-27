/**
 * Program Tugas 2 - Dokumentasi dan README
 * Mata Kuliah: Pemrograman Lanjut - Modul 3
 * Tujuan: Menambahkan dokumentasi JavaDoc dan README.md
 */

import java.util.Scanner;

public class Main {

    /**
     * Metode utama program.
     * Program ini menghitung nilai akhir mahasiswa dan menentukan kelulusan.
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

        System.out.println("\n=== HASIL NILAI ===");
        System.out.println("Nama  : " + nama);
        System.out.println("Nilai : " + nilai);
        System.out.println("Status: " + hasil);
        System.out.println("Huruf Mutu: " + huruf);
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
     * Method untuk mengecek kelulusan berdasarkan nilai.
     *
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
}