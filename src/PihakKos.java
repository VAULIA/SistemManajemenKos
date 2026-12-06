public abstract class PihakKos {
    private String nama;
    private String noTelepon;

    public PihakKos() {
    }

    public PihakKos(String nama, String noTelepon) {
        this.nama = nama;
        this.noTelepon = noTelepon;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public String getDataPihakKos() {
        String n = (nama != null && !nama.isBlank()) ? nama : "-";
        String telp = (noTelepon != null && !noTelepon.isBlank()) ? noTelepon : "-";
        return "Nama: " + n + " | No. Telepon: " + telp;
    }

    public abstract String getRingkasan();
}