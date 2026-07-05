package uas;

public class DonasiBarang extends Donasi {

    private String namaBarang;
    private int jumlahBarang;
    private String kondisiBarang;

    public DonasiBarang(String idDonasi, String namaDonatur, String tanggal, String namaBarang, int jumlahBarang, String kondisiBarang) {
        super(idDonasi, namaDonatur, tanggal);
        this.namaBarang = namaBarang;
        this.jumlahBarang = jumlahBarang;
        this.kondisiBarang = kondisiBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public int getJumlahBarang() {
        return jumlahBarang;
    }

    public void setJumlahBarang(int jumlahBarang) {
        this.jumlahBarang = jumlahBarang;
    }

    public String getKondisiBarang() {
        return kondisiBarang;
    }

    public void setKondisiBarang(String kondisiBarang) {
        this.kondisiBarang = kondisiBarang;
    }

    @Override
    public String info() {
        return "[DONASI BARANG] ID: " + getIdDonasi()
                + " | Donatur: " + getNamaDonatur()
                + " | Tanggal: " + getTanggal()
                + " | Barang: " + namaBarang
                + " | Jumlah: " + jumlahBarang
                + " | Kondisi: " + kondisiBarang;
    }

    @Override
    public String keBaris() {
        return "BARANG;" + getIdDonasi()
                + ";" + getNamaDonatur()
                + ";" + getTanggal()
                + ";" + namaBarang
                + ";" + jumlahBarang
                + ";" + kondisiBarang;
    }
}