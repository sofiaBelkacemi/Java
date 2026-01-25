package game.tile;

public enum Colors {
    RED("\033[0;31m"),BLUE("\033[0;34m"),GREEN("\033[0;32m"),YELLOW("\033[0;33m");
    public final String col;

    private Colors(String col) {
        this.col = col;
    }

}
