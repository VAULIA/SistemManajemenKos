import java.time.LocalDate;

public class Transaksi {
    private int idTransaksi;
    private int idPenghuni;
    private String nomorKamar;
    private LocalDate tanggalMulai;
    private LocalDate tanggalSelesai;

    public Transaksi() {
    }

    public Transaksi(int idTransaksi, int idPenghuni, String nomorKamar, LocalDate tanggalMulai, LocalDate tanggalSelesai) {
        this.idTransaksi = idTransaksi;
        this.idPenghuni = idPenghuni;
        this.nomorKamar = nomorKamar;
        this.tanggalMulai = tanggalMulai;
        this.tanggalSelesai = tanggalSelesai;
    }

    public int getIdTransaksi() { return idTransaksi; }
    public void setIdTransaksi(int idTransaksi) { this.idTransaksi = idTransaksi; }
    public int getIdPenghuni() { return idPenghuni; }
    public void setIdPenghuni(int idPenghuni) { this.idPenghuni = idPenghuni; }
    public String getNomorKamar() { return nomorKamar; }
    public void setNomorKamar(String nomorKamar) { this.nomorKamar = nomorKamar; }
    public LocalDate getTanggalMulai() { return tanggalMulai; }
    public void setTanggalMulai(LocalDate tanggalMulai) { this.tanggalMulai = tanggalMulai; }
    public LocalDate getTanggalSelesai() { return tanggalSelesai; }
    public void setTanggalSelesai(LocalDate tanggalSelesai) { this.tanggalSelesai = tanggalSelesai; }

    public String getRingkasan() {
        return "Transaksi #" + idTransaksi + " | Kamar " + nomorKamar;
    }
}
