public class PemilikKos extends PihakKos {
    private int idPemilik;
    private String username;
    private String password;

    public PemilikKos() {
    }

    public PemilikKos(int idPemilik, String nama, String noTelepon, String username, String password) {
        super(nama, noTelepon);
        this.idPemilik = idPemilik;
        this.username = username;
        this.password = password;
    }

    public int getIdPemilik() {
        return idPemilik;
    }

    public void setIdPemilik(int idPemilik) {
        this.idPemilik = idPemilik;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean login(String inputUsername, String inputPassword) {
        if (inputUsername == null || inputPassword == null || inputUsername.isBlank() || inputPassword.isBlank()) {
            return false;
        }

        if ("koskosan".equals(inputUsername.trim()) && "12345".equals(inputPassword)) {
            this.idPemilik = 1;
            setNama("kosku");
            setNoTelepon("08123456");
            this.username = "koskosan";
            this.password = null;
            return true;
        }
        return false;
    }

    public void logout() {
        this.idPemilik = 0;
        setNama(null);
        setNoTelepon(null);
        this.username = null;
        this.password = null;
    }

    public String getDataPemilik() {
        return "ID Pemilik: " + idPemilik + " | " + getDataPihakKos() + " | Username: " + (username != null ? username : "-");
    }

    @Override
    public String getRingkasan() {
        return "PemilikKos [ID=" + idPemilik + ", Nama=" + getNama() + ", Username=" + username + "]";
    }
}