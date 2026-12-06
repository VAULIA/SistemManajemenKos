import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class FormLoginGUI extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnMasuk;
    private JLabel lblPesan;

    public FormLoginGUI() {
        setTitle("Login Pemilik Kos - Aplikasi Manajemen Kos");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(246, 247, 248));
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());

        JPanel kartuLogin = new JPanel(new GridBagLayout());
        kartuLogin.setBackground(Color.WHITE);
        kartuLogin.setPreferredSize(new Dimension(350, 295));
        kartuLogin.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 229, 232), 1, true),
                BorderFactory.createEmptyBorder(24, 28, 24, 28)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        JLabel lblJudul = new JLabel("Manajemen Kos");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblJudul.setForeground(new Color(27, 107, 80));
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 2, 0);
        kartuLogin.add(lblJudul, gbc);

        JLabel lblSubjudul = new JLabel("Masuk sebagai Pemilik Kos");
        lblSubjudul.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblSubjudul.setForeground(new Color(95, 102, 110));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 16, 0);
        kartuLogin.add(lblSubjudul, gbc);

        JLabel lblUser = new JLabel("Username");
        lblUser.setFont(new Font("SansSerif", Font.PLAIN, 12));
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 4, 0);
        kartuLogin.add(lblUser, gbc);

        txtUsername = new JTextField();
        txtUsername.setPreferredSize(new Dimension(0, 34));
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 12, 0);
        kartuLogin.add(txtUsername, gbc);

        JLabel lblPass = new JLabel("Password");
        lblPass.setFont(new Font("SansSerif", Font.PLAIN, 12));
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 4, 0);
        kartuLogin.add(lblPass, gbc);

        txtPassword = new JPasswordField();
        txtPassword.setPreferredSize(new Dimension(0, 34));
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 16, 0);
        kartuLogin.add(txtPassword, gbc);

        btnMasuk = new JButton("Masuk");
        btnMasuk.setPreferredSize(new Dimension(0, 36));
        btnMasuk.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnMasuk.setBackground(new Color(74, 128, 106));
        btnMasuk.setForeground(Color.WHITE);
        btnMasuk.setFocusPainted(false);
        btnMasuk.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnMasuk.addActionListener(e -> prosesLogin());
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 8, 0);
        kartuLogin.add(btnMasuk, gbc);

        lblPesan = new JLabel(" ");
        lblPesan.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblPesan.setForeground(new Color(180, 45, 45));
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 0, 0);
        kartuLogin.add(lblPesan, gbc);

        txtPassword.addActionListener(e -> prosesLogin());
        add(kartuLogin, new GridBagConstraints());
    }

    private void prosesLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        PemilikKos pemilik = new PemilikKos();
        if (pemilik.login(username, password)) {
            JOptionPane.showMessageDialog(this, "Selamat datang, " + pemilik.getNama() + "!");
            new FormKosGUI(pemilik).setVisible(true);
            dispose();
        } else {
            lblPesan.setText("Username atau password tidak sesuai.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormLoginGUI().setVisible(true));
    }
}