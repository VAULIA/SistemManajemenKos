import java.util.ArrayList;
import java.util.List;

public class Kos {
    private final List<Kamar> daftarKamar = new ArrayList<>();
    private final List<Penghuni> daftarPenghuni = new ArrayList<>();
    private final List<Transaksi> daftarTransaksi = new ArrayList<>();
    private final List<Pembayaran> daftarPembayaran = new ArrayList<>();

    public List<Kamar> getDaftarKamar() {
        return daftarKamar;
    }

    public List<Penghuni> getDaftarPenghuni() {
        return daftarPenghuni;
    }

    public List<Transaksi> getDaftarTransaksi() {
        return daftarTransaksi;
    }

    public List<Pembayaran> getDaftarPembayaran() {
        return daftarPembayaran;
    }

    public void muatDataDashboard() {
    
    }

    public long getBelumLunas() {
        return daftarPembayaran.stream()
                .filter(pb -> !"Lunas".equalsIgnoreCase(pb.getStatusPembayaran()))
                .count();
    }

    public String getDashboard() {
        muatDataDashboard();
        long terisi = daftarKamar.stream().filter(k -> "Terisi".equalsIgnoreCase(k.getStatusKamar())).count();
        long kosong = daftarKamar.stream().filter(k -> "Kosong".equalsIgnoreCase(k.getStatusKamar())).count();
        long lunas = daftarPembayaran.stream().filter(pb -> "Lunas".equalsIgnoreCase(pb.getStatusPembayaran())).count();

        return "Kamar: " + daftarKamar.size() + " (Terisi: " + terisi + ", Kosong: " + kosong + ")" +
               " | Penghuni: " +  daftarPenghuni.size() +
               " | Lunas: " + lunas +
               " | Belum Lunas: " + getBelumLunas();
    }
}