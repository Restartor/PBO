package Projek;
public class Game {
    private String judul;
    private String status;

    // setter untuk mengubah data game
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // getter untuk mengambil data game
    public String getJudul() {
        return judul;
    }

    public String getStatus() {
        return status;
    }

    public String getJenisGame() {
        return "Game umum";
    }

    // method yang akan di-override subclass (polymorphism)
    public String mainkan() {
        return "Dimainkan secara umum";
    }
}
