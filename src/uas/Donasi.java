package uas;

public abstract class Donasi {

    private String idDonasi;
    private String namaDonatur;
    private String tanggal;

    public Donasi(String idDonasi, String namaDonatur, String tanggal) {
        this.idDonasi = idDonasi;
        this.namaDonatur = namaDonatur;
        this.tanggal = tanggal;
    }

    public String getIdDonasi() {
        return idDonasi;
    }

    public void setIdDonasi(String idDonasi) {
        this.idDonasi = idDonasi;
    }

    public String getNamaDonatur() {
        return namaDonatur;
    }

    public void setNamaDonatur(String namaDonatur) {
        this.namaDonatur = namaDonatur;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public abstract String info();

    public abstract String keBaris();
}