package Projek;
// hierarchical inheritance: subclass mewarisi Game
public class ConsoleGame extends Game {
    @Override
    public String getJenisGame() {
        return "Console";
    }

    @Override
    public String mainkan() {
        return "Dimainkan dengan controller di TV";
    }
}
