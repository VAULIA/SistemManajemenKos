import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class FormKosGUI extends JFrame {
    private static final Color WARNA_BG = new Color(246, 247, 248);
    private static final Color WARNA_HIJAU_GELAP = new Color(27, 107, 80);
    private static final Color WARNA_BORDER = new Color(228, 232, 236);

    private final Kos kos;
    private final PemilikKos pemilikAktif;

    private JLabel lblJumlahKamar;
    private JLabel lblKamarTerisi;
    private JLabel lblKamarKosong;
    private JLabel lblJumlahPenghuni;
    private JLabel lblPembayaranLunas;
    private JLabel lblBelumLunas;
    private JTextArea areaRingkasanDashboard;
    private DefaultTableModel modelHistoryPembayaran;
    private JTable tabelHistoryPembayaran;

    public FormKosGUI() {
        this(buatPemilikDefault());
    }

    public FormKosGUI(PemilikKos pemilikAktif) {
        this.kos = new Kos();
        this.pemilikAktif = pemilikAktif != null ? pemilikAktif : buatPemilikDefault();

        setTitle("Aplikasi Manajemen Kos Berbasis Desktop");
        setSize(1020, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(WARNA_BG);

        initComponents();
        refreshDashboard();
    }

    private static PemilikKos buatPemilikDefault() {
        PemilikKos p = new PemilikKos();
        p.setIdPemilik(1);
        p.setNama("Pemilik Kos");
        p.setNoTelepon("-");
        p.setUsername("admin");
        return p;
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        add(buatSidebar(), BorderLayout.WEST);

        JPanel panelKonten = new JPanel(new CardLayout());
        panelKonten.setBackground(WARNA_BG);
        panelKonten.add(buatPanelDashboard(), "DASHBOARD");
        add(panelKonten, BorderLayout.CENTER);
    }

    private JPanel buatSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(215, 0));
        sidebar.setBackground(Color.WHITE);
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, WARNA_BORDER));

        JPanel headerSide = new JPanel();
        headerSide.setLayout(new BoxLayout(headerSide, BoxLayout.Y_AXIS));
        headerSide.setBackground(Color.WHITE);
        headerSide.setBorder(BorderFactory.createEmptyBorder(20, 18, 16, 18));

        JLabel lblBrand = new JLabel("Manajemen Kos");
        lblBrand.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblBrand.setForeground(WARNA_HIJAU_GELAP);

        JLabel lblSub = new JLabel("Sistem Pencatatan Sewa");
        lblSub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblSub.setForeground(new Color(110, 118, 126));

        headerSide.add(lblBrand);
        headerSide.add(Box.createVerticalStrut(3));
        headerSide.add(lblSub);
        sidebar.add(headerSide, BorderLayout.NORTH);

        JPanel menuList = new JPanel();
        menuList.setLayout(new BoxLayout(menuList, BoxLayout.Y_AXIS));
        menuList.setBackground(Color.WHITE);
        menuList.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        // Dashboard button
        JButton btnDashboard = new JButton("Dashboard");
        btnDashboard.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnDashboard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btnDashboard.setHorizontalAlignment(JButton.LEFT);
        btnDashboard.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnDashboard.setBackground(new Color(230, 242, 237));
        btnDashboard.setForeground(WARNA_HIJAU_GELAP);
        btnDashboard.setFocusPainted(false);
        btnDashboard.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDashboard.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnDashboard.addActionListener(e -> refreshDashboard());

        menuList.add(btnDashboard);
        sidebar.add(menuList, BorderLayout.CENTER);

        JPanel footerSide = new JPanel();
        footerSide.setLayout(new BoxLayout(footerSide, BoxLayout.Y_AXIS));
        footerSide.setBackground(Color.WHITE);
        footerSide.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, WARNA_BORDER),
                BorderFactory.createEmptyBorder(14, 16, 16, 16)));

        JLabel lblMasuk = new JLabel("Masuk sebagai");
        lblMasuk.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblMasuk.setForeground(new Color(110, 118, 126));

        JLabel lblNamaPemilik = new JLabel("Pemilik: " + pemilikAktif.getNama());
        lblNamaPemilik.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblNamaPemilik.setForeground(new Color(30, 35, 40));

        JButton btnLogout = new JButton("Keluar (Logout)");
        btnLogout.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnLogout.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        btnLogout.setBackground(Color.WHITE);
        btnLogout.setForeground(new Color(175, 45, 45));
        btnLogout.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(e -> prosesLogout());

        footerSide.add(lblMasuk);
        footerSide.add(Box.createVerticalStrut(2));
        footerSide.add(lblNamaPemilik);
        footerSide.add(Box.createVerticalStrut(10));
        footerSide.add(btnLogout);

        sidebar.add(footerSide, BorderLayout.SOUTH);
        return sidebar;
    }

    private void prosesLogout() {
        int konfirmasi = JOptionPane.showConfirmDialog(
                this, "Yakin ingin keluar dari akun pemilik kos?", "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            pemilikAktif.logout();
            new FormLoginGUI().setVisible(true);
            dispose();
        }
    }

    private JPanel buatPanelDashboard() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(WARNA_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 32, 20, 32));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel lblJudul = new JLabel("Dashboard");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 20));
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> refreshDashboard());
        header.add(lblJudul, BorderLayout.WEST);
        header.add(btnRefresh, BorderLayout.EAST);
        panel.add(header, BorderLayout.NORTH);

        JPanel tengah = new JPanel(new BorderLayout(0, 14));
        tengah.setOpaque(false);

        JPanel gridKartu = new JPanel(new GridLayout(2, 3, 18, 18));
        gridKartu.setOpaque(false);

        lblJumlahKamar = new JLabel("0");
        lblKamarTerisi = new JLabel("0");
        lblKamarKosong = new JLabel("0");
        lblJumlahPenghuni = new JLabel("0");
        lblPembayaranLunas = new JLabel("0");
        lblBelumLunas = new JLabel("0");

        gridKartu.add(buatKartuStatistik("Jumlah Kamar", lblJumlahKamar));
        gridKartu.add(buatKartuStatistik("Kamar Terisi", lblKamarTerisi));
        gridKartu.add(buatKartuStatistik("Kamar Kosong", lblKamarKosong));
        gridKartu.add(buatKartuStatistik("Jumlah Penghuni", lblJumlahPenghuni));
        gridKartu.add(buatKartuStatistik("Pembayaran Lunas", lblPembayaranLunas));
        gridKartu.add(buatKartuStatistik("Belum Lunas", lblBelumLunas));

        areaRingkasanDashboard = new JTextArea(2, 40);
        areaRingkasanDashboard.setEditable(false);
        areaRingkasanDashboard.setFont(new Font("SansSerif", Font.PLAIN, 12));
        areaRingkasanDashboard.setBackground(Color.WHITE);
        areaRingkasanDashboard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(WARNA_BORDER, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        JPanel atasDashboard = new JPanel(new BorderLayout(0, 10));
        atasDashboard.setOpaque(false);
        atasDashboard.add(gridKartu, BorderLayout.CENTER);
        atasDashboard.add(areaRingkasanDashboard, BorderLayout.SOUTH);
        tengah.add(atasDashboard, BorderLayout.NORTH);

        JPanel panelHistory = new JPanel(new BorderLayout(0, 8));
        panelHistory.setOpaque(false);
        JLabel lblHistory = new JLabel("History Pembayaran");
        lblHistory.setFont(new Font("SansSerif", Font.BOLD, 15));
        panelHistory.add(lblHistory, BorderLayout.NORTH);

        modelHistoryPembayaran = new DefaultTableModel(
                new String[] { "ID Bayar", "ID Transaksi", "Tanggal bayar", "Sewa", "Denda", "Total", "Status" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelHistoryPembayaran = new JTable(modelHistoryPembayaran);
        tabelHistoryPembayaran.setRowHeight(28);
        tabelHistoryPembayaran.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollHistory = new JScrollPane(tabelHistoryPembayaran);
        scrollHistory.setPreferredSize(new Dimension(0, 165));
        panelHistory.add(scrollHistory, BorderLayout.CENTER);

        tengah.add(panelHistory, BorderLayout.CENTER);
        panel.add(tengah, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatKartuStatistik(String judul, JLabel lblNilai) {
        JPanel kartu = new JPanel(new BorderLayout());
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(WARNA_BORDER, 1, true),
                BorderFactory.createEmptyBorder(14, 18, 24, 18)));

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblJudul.setForeground(new Color(80, 88, 96));

        lblNilai.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblNilai.setForeground(new Color(25, 28, 31));

        kartu.add(lblJudul, BorderLayout.NORTH);
        kartu.add(lblNilai, BorderLayout.SOUTH);
        return kartu;
    }

    private void refreshDashboard() {
        areaRingkasanDashboard.setText(kos.getDashboard());

        int totalKamar = kos.getDaftarKamar().size();
        long kamarTerisi = kos.getDaftarKamar().stream()
                .filter(k -> "Terisi".equalsIgnoreCase(k.getStatusKamar()))
                .count();
        long kamarKosong = kos.getDaftarKamar().stream()
                .filter(k -> "Kosong".equalsIgnoreCase(k.getStatusKamar()))
                .count();

        lblJumlahKamar.setText(String.valueOf(totalKamar));
        lblKamarTerisi.setText(String.valueOf(kamarTerisi));
        lblKamarKosong.setText(String.valueOf(kamarKosong));
        lblJumlahPenghuni.setText(String.valueOf(kos.getDaftarPenghuni().size()));

        modelHistoryPembayaran.setRowCount(0);
        long lunasCount = 0;
        for (Pembayaran pb : kos.getDaftarPembayaran()) {
            if ("Lunas".equalsIgnoreCase(pb.getStatusPembayaran())) {
                lunasCount++;
            }
            modelHistoryPembayaran.addRow(new Object[] {
                    pb.getIdPembayaran(),
                    pb.getIdTransaksi(),
                    pb.getTanggalBayar(),
                    pb.getJumlahSewa(),
                    pb.getDenda(),
                    pb.getTotalBayar(),
                    pb.getStatusPembayaran()
            });
        }

        lblPembayaranLunas.setText(String.valueOf(lunasCount));
        lblBelumLunas.setText(String.valueOf(kos.getBelumLunas()));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormLoginGUI().setVisible(true));
    }
}