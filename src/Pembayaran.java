import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Pembayaran {
    private static final long TARIF_DENDA_PER_HARI = 25000L;

    private int idPembayaran;
    private int idTransaksi;
    private int idPemilik;
    private BigDecimal jumlahSewa;
    private LocalDate tanggalBayar;
    private LocalDate batasBayar;
    private BigDecimal denda;
    private BigDecimal totalBayar;
    private String statusPembayaran;

    public Pembayaran() {
        this.jumlahSewa = BigDecimal.ZERO;
        this.denda = BigDecimal.ZERO;
        this.totalBayar = BigDecimal.ZERO;
    }

    public Pembayaran(int idPembayaran, int idTransaksi, int idPemilik, BigDecimal jumlahSewa,
                      LocalDate tanggalBayar, LocalDate batasBayar, String statusPembayaran) {
        this.idPembayaran = idPembayaran;
        this.idTransaksi = idTransaksi;
        this.idPemilik = idPemilik;
        this.jumlahSewa = jumlahSewa != null ? jumlahSewa : BigDecimal.ZERO;
        this.tanggalBayar = tanggalBayar;
        this.batasBayar = batasBayar;
        this.statusPembayaran = statusPembayaran;
        hitungDenda();
        hitungTotalBayar();
    }

    public int getIdPembayaran() { return idPembayaran; }
    public void setIdPembayaran(int idPembayaran) { this.idPembayaran = idPembayaran; }
    public int getIdTransaksi() { return idTransaksi; }
    public void setIdTransaksi(int idTransaksi) { this.idTransaksi = idTransaksi; }
    public int getIdPemilik() { return idPemilik; }
    public void setIdPemilik(int idPemilik) { this.idPemilik = idPemilik; }
    public BigDecimal getJumlahSewa() { return jumlahSewa; }
    public void setJumlahSewa(BigDecimal jumlahSewa) { this.jumlahSewa = jumlahSewa; }
    public LocalDate getTanggalBayar() { return tanggalBayar; }
    public void setTanggalBayar(LocalDate tanggalBayar) { this.tanggalBayar = tanggalBayar; }
    public LocalDate getBatasBayar() { return batasBayar; }
    public void setBatasBayar(LocalDate batasBayar) { this.batasBayar = batasBayar; }
    public BigDecimal getDenda() { return denda; }
    public BigDecimal getTotalBayar() { return totalBayar; }
    public String getStatusPembayaran() { return statusPembayaran; }
    public void setStatusPembayaran(String statusPembayaran) { this.statusPembayaran = statusPembayaran; }

    public BigDecimal hitungDenda() {
        if (tanggalBayar != null && batasBayar != null && tanggalBayar.isAfter(batasBayar)) {
            long hari = ChronoUnit.DAYS.between(batasBayar, tanggalBayar);
            this.denda = BigDecimal.valueOf(hari * TARIF_DENDA_PER_HARI);
        } else {
            this.denda = BigDecimal.ZERO;
        }
        return this.denda;
    }

    public BigDecimal hitungTotalBayar() {
        BigDecimal sewa = jumlahSewa != null ? jumlahSewa : BigDecimal.ZERO;
        BigDecimal d = denda != null ? denda : hitungDenda();
        this.totalBayar = sewa.add(d);
        return this.totalBayar;
    }

    public String getRingkasan() {
        return "Pembayaran #" + idPembayaran + " | Total: Rp " + totalBayar + " (" + statusPembayaran + ")";
    }
}