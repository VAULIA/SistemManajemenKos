public class Penghuni extends PihakKos {
    private int idPenghuni;
    private String alamat;

    public Penghuni() {
    }

    public Penghuni(int idPenghuni, String nama, String noTelepon, String alamat) {
        super(nama, noTelepon);
        this.idPenghuni = idPenghuni;
        this.alamat = alamat;
    }

    public int getIdPenghuni() { return idPenghuni; }
    public void setIdPenghuni(int idPenghuni) { this.idPenghuni = idPenghuni; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    public String getDataPenghuni() {
        return "ID: " + idPenghuni + " | " + getDataPihakKos() + " | Alamat: " + alamat;
    }

    @Override
    public String getRingkasan() {
        return "Penghuni #" + idPenghuni + " - " + getNama();
    }
}