package Projek;
public class MobileGame extends Game {
    @Override
    public String getJenisGame() {
        return "Mobile";
    }

    @Override
    public String mainkan() {
        return "Dimainkan dengan layar sentuh";
    }
}
