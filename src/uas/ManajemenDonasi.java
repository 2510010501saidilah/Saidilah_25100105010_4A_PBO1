package uas;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ManajemenDonasi {

    private ArrayList<Donasi> daftarDonasi;
    private ArrayList<PenerimaBantuan> daftarPenerima;
    private String[] kategoriBantuan;

    public ManajemenDonasi() {
        daftarDonasi = new ArrayList<>();
        daftarPenerima = new ArrayList<>();
        kategoriBantuan = new String[]{"Sembako", "Pendidikan", "Kesehatan", "Bencana"};
    }

    public void tampilkanKategori() {
        System.out.println("Kategori Bantuan:");
        for (int i = 0; i < kategoriBantuan.length; i++) {
            System.out.println((i + 1) + ". " + kategoriBantuan[i]);
        }
    }

    public void tambahDonasi(Donasi donasi) {
        daftarDonasi.add(donasi);
        System.out.println("Data donasi berhasil ditambahkan.");
    }

    public void tambahPenerima(PenerimaBantuan penerima) {
        daftarPenerima.add(penerima);
        System.out.println("Data penerima bantuan berhasil ditambahkan.");
    }

    public void tampilkanSemuaDonasi() {
        if (daftarDonasi.isEmpty()) {
            System.out.println("Belum ada data donasi.");
        } else {
            for (Donasi donasi : daftarDonasi) {
                System.out.println(donasi.info());
            }
        }
    }

    public void tampilkanSemuaPenerima() {
        if (daftarPenerima.isEmpty()) {
            System.out.println("Belum ada data penerima bantuan.");
        } else {
            for (PenerimaBantuan penerima : daftarPenerima) {
                System.out.println(penerima.info());
            }
        }
    }

    public double hitungTotalDonasiUang() {
        double total = 0;
        for (Donasi donasi : daftarDonasi) {
            if (donasi instanceof DonasiUang) {
                DonasiUang uang = (DonasiUang) donasi;
                total = total + uang.getNominal();
            }
        }
        return total;
    }

    public void salurkanBantuan(String idPenerima) {
        boolean ditemukan = false;
        for (PenerimaBantuan penerima : daftarPenerima) {
            if (penerima.getIdPenerima().equalsIgnoreCase(idPenerima)) {
                penerima.setSudahMenerima(true);
                ditemukan = true;
                System.out.println("Bantuan berhasil disalurkan kepada " + penerima.getNamaPenerima());
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("ID penerima tidak ditemukan.");
        }
    }

    public void simpanDonasiKeFile(String namaFile) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            for (Donasi donasi : daftarDonasi) {
                writer.write(donasi.keBaris());
                writer.newLine();
            }
            System.out.println("Data donasi berhasil disimpan ke file " + namaFile);
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menyimpan file: " + e.getMessage());
        }
    }

    public void muatDonasiDariFile(String namaFile) {
        daftarDonasi.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                try {
                    String[] data = baris.split(";");
                    if (data[0].equalsIgnoreCase("UANG")) {
                        DonasiUang uang = new DonasiUang(data[1], data[2], data[3], data[4], Double.parseDouble(data[5]));
                        daftarDonasi.add(uang);
                    } else if (data[0].equalsIgnoreCase("BARANG")) {
                        DonasiBarang barang = new DonasiBarang(data[1], data[2], data[3], data[4], Integer.parseInt(data[5]), data[6]);
                        daftarDonasi.add(barang);
                    }
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    System.out.println("Ada baris data yang rusak dan dilewati: " + baris);
                }
            }
            System.out.println("Data donasi berhasil dimuat dari file " + namaFile);
        } catch (IOException e) {
            System.out.println("File belum ada atau gagal dibaca: " + e.getMessage());
        }
    }
}