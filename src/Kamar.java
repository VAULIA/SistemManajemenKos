import java.math.BigDecimal;

public class Kamar {
    private String nomorKamar;
    private String tipeKamar;
    private BigDecimal hargaKamar;
    private String statusKamar;

    public Kamar() {
    }

    public Kamar(String nomorKamar, String tipeKamar, BigDecimal hargaKamar, String statusKamar) {
        this.nomorKamar = nomorKamar;
        this.tipeKamar = tipeKamar;
        this.hargaKamar = hargaKamar;
        this.statusKamar = statusKamar;
    }

    public String getNomorKamar() { return nomorKamar; }
    public void setNomorKamar(String nomorKamar) { this.nomorKamar = nomorKamar; }
    public String getTipeKamar() { return tipeKamar; }
    public void setTipeKamar(String tipeKamar) { this.tipeKamar = tipeKamar; }
    public BigDecimal getHargaKamar() { return hargaKamar; }
    public void setHargaKamar(BigDecimal hargaKamar) { this.hargaKamar = hargaKamar; }
    public String getStatusKamar() { return statusKamar; }
    public void setStatusKamar(String statusKamar) { this.statusKamar = statusKamar; }

    public String getInformasiKamar() {
        return "Kamar " + nomorKamar + " (" + tipeKamar + ") - Rp " + hargaKamar + " [" + statusKamar + "]";
    }

    public String getRingkasan() {
        return getInformasiKamar();
    }
}