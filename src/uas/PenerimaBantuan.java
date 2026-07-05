package uas;

public class PenerimaBantuan {

    private String idPenerima;
    private String namaPenerima;
    private String alamat;
    private int jumlahTanggungan;
    private boolean sudahMenerima;

    public PenerimaBantuan(String idPenerima, String namaPenerima, String alamat, int jumlahTanggungan) {
        this.idPenerima = idPenerima;
        this.namaPenerima = namaPenerima;
        this.alamat = alamat;
        this.jumlahTanggungan = jumlahTanggungan;
        this.sudahMenerima = false;
    }

    public String getIdPenerima() {
        return idPenerima;
    }

    public void setIdPenerima(String idPenerima) {
        this.idPenerima = idPenerima;
    }

    public String getNamaPenerima() {
        return namaPenerima;
    }

    public void setNamaPenerima(String namaPenerima) {
        this.namaPenerima = namaPenerima;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public int getJumlahTanggungan() {
        return jumlahTanggungan;
    }

    public void setJumlahTanggungan(int jumlahTanggungan) {
        this.jumlahTanggungan = jumlahTanggungan;
    }

    public boolean isSudahMenerima() {
        return sudahMenerima;
    }

    public void setSudahMenerima(boolean sudahMenerima) {
        this.sudahMenerima = sudahMenerima;
    }

    public String info() {
        String status = sudahMenerima ? "Sudah menerima bantuan" : "Belum menerima bantuan";
        return "ID: " + idPenerima
                + " | Nama: " + namaPenerima
                + " | Alamat: " + alamat
                + " | Tanggungan: " + jumlahTanggungan
                + " | Status: " + status;
    }
}