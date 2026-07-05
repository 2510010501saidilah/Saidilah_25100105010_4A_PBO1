package uas;

public class DonasiUang extends Donasi {

    private String kategori;
    private double nominal;

    public DonasiUang(String idDonasi, String namaDonatur, String tanggal, String kategori, double nominal) {
        super(idDonasi, namaDonatur, tanggal);
        this.kategori = kategori;
        this.nominal = nominal;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public double getNominal() {
        return nominal;
    }

    public void setNominal(double nominal) {
        this.nominal = nominal;
    }

    @Override
    public String info() {
        return "[DONASI UANG] ID: " + getIdDonasi()
                + " | Donatur: " + getNamaDonatur()
                + " | Tanggal: " + getTanggal()
                + " | Kategori: " + kategori
                + " | Nominal: Rp" + nominal;
    }

    @Override
    public String keBaris() {
        return "UANG;" + getIdDonasi()
                + ";" + getNamaDonatur()
                + ";" + getTanggal()
                + ";" + kategori
                + ";" + nominal;
    }
}