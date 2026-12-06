package Projek;
public class PCGame extends Game {
    @Override
    public String getJenisGame() {
        return "PC";
    }

    @Override
    public String mainkan() {
        return "Dimainkan dengan keyboard dan mouse";
    }
}
