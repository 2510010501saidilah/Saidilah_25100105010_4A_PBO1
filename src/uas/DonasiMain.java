package uas;

import java.util.Scanner;

public class DonasiMain {

    private static Scanner input = new Scanner(System.in);
    private static ManajemenDonasi sistem = new ManajemenDonasi();

    public static void main(String[] args) {
        sistem.tambahDonasi(new DonasiUang("DU001", "Fajar", "05-07-2026", "Pendidikan", 150000));
        sistem.tambahDonasi(new DonasiBarang("DB001", "Riza", "05-07-2026", "Beras", 10, "Baik"));
        sistem.tambahPenerima(new PenerimaBantuan("PB001", "Ossama", "Banjarmasin", 3));

        int pilihan;

        do {
            tampilkanMenu();
            pilihan = bacaInt("Pilih menu: ");
            prosesMenu(pilihan);
        } while (pilihan != 0);

        input.close();
    }

    private static void tampilkanMenu() {
        System.out.println("\n=== SISTEM PENGELOLAAN DONASI DAN BANTUAN SOSIAL UPZ BANK KALSEL ===");
        System.out.println("1. Tambah Donasi Uang");
        System.out.println("2. Tambah Donasi Barang");
        System.out.println("3. Tambah Penerima Bantuan");
        System.out.println("4. Tampilkan Semua Donasi");
        System.out.println("5. Tampilkan Semua Penerima");
        System.out.println("6. Salurkan Bantuan");
        System.out.println("7. Hitung Total Donasi Uang");
        System.out.println("8. Tampilkan Kategori Bantuan");
        System.out.println("9. Simpan Donasi ke File");
        System.out.println("10. Muat Donasi dari File");
        System.out.println("0. Keluar");
    }

    private static void prosesMenu(int pilihan) {
        switch (pilihan) {
            case 1:
                inputDonasiUang();
                break;
            case 2:
                inputDonasiBarang();
                break;
            case 3:
                inputPenerima();
                break;
            case 4:
                sistem.tampilkanSemuaDonasi();
                break;
            case 5:
                sistem.tampilkanSemuaPenerima();
                break;
            case 6:
                salurkanBantuan();
                break;
            case 7:
                System.out.println("Total donasi uang: Rp" + sistem.hitungTotalDonasiUang());
                break;
            case 8:
                sistem.tampilkanKategori();
                break;
            case 9:
                sistem.simpanDonasiKeFile("donasi.txt");
                break;
            case 10:
                sistem.muatDonasiDariFile("donasi.txt");
                break;
            case 0:
                System.out.println("Program selesai. Terima kasih.");
                break;
            default:
                System.out.println("Pilihan menu tidak tersedia.");
        }
    }

    private static void inputDonasiUang() {
        System.out.println("\n--- Tambah Donasi Uang ---");
        String id = bacaText("ID Donasi: ");
        String nama = bacaText("Nama Donatur: ");
        String tanggal = bacaText("Tanggal Donasi: ");
        String kategori = bacaText("Kategori Bantuan: ");
        double nominal = bacaDouble("Nominal Donasi: ");

        if (nominal <= 0) {
            System.out.println("Nominal harus lebih dari 0.");
        } else {
            DonasiUang donasi = new DonasiUang(id, nama, tanggal, kategori, nominal);
            sistem.tambahDonasi(donasi);
        }
    }

    private static void inputDonasiBarang() {
        System.out.println("\n--- Tambah Donasi Barang ---");
        String id = bacaText("ID Donasi: ");
        String nama = bacaText("Nama Donatur: ");
        String tanggal = bacaText("Tanggal Donasi: ");
        String namaBarang = bacaText("Nama Barang: ");
        int jumlah = bacaInt("Jumlah Barang: ");
        String kondisi = bacaText("Kondisi Barang: ");

        if (jumlah <= 0) {
            System.out.println("Jumlah barang harus lebih dari 0.");
        } else {
            DonasiBarang donasi = new DonasiBarang(id, nama, tanggal, namaBarang, jumlah, kondisi);
            sistem.tambahDonasi(donasi);
        }
    }

    private static void inputPenerima() {
        System.out.println("\n--- Tambah Penerima Bantuan ---");
        String id = bacaText("ID Penerima: ");
        String nama = bacaText("Nama Penerima: ");
        String alamat = bacaText("Alamat: ");
        int tanggungan = bacaInt("Jumlah Tanggungan: ");

        if (tanggungan < 0) {
            System.out.println("Jumlah tanggungan tidak boleh negatif.");
        } else {
            PenerimaBantuan penerima = new PenerimaBantuan(id, nama, alamat, tanggungan);
            sistem.tambahPenerima(penerima);
        }
    }

    private static void salurkanBantuan() {
        System.out.println("\n--- Salurkan Bantuan ---");
        String id = bacaText("Masukkan ID Penerima: ");
        sistem.salurkanBantuan(id);
    }

    private static String bacaText(String pesan) {
        System.out.print(pesan);
        return input.nextLine();
    }

    private static int bacaInt(String pesan) {
        while (true) {
            try {
                System.out.print(pesan);
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat.");
            }
        }
    }

    private static double bacaDouble(String pesan) {
        while (true) {
            try {
                System.out.print(pesan);
                return Double.parseDouble(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }
}