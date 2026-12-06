package pertemuan9asli;

// hierarchical inheritance: subclass mewarisi Game
public class ConsoleGame extends Game {
    @Override
    public String getJenisGame() {
        return "Console";
    }
}