public class Floor {
    private final int level;
    private final HallButton upButton;
    private final HallButton downButton;
    private final Display display;

    public Floor(int level) {
        this.level = level;
        this.upButton = new HallButton(level, Direction.UP);
        this.downButton = new HallButton(level, Direction.DOWN);
        this.display = new Display();
    }

    public void pressUp() {
        upButton.press();
    }

    public void pressDown() {
        downButton.press();
    }

    public HallButton getUpButton() { return upButton; }
    public HallButton getDownButton() { return downButton; }
    public Display getDisplay() { return display; }
    public int getLevel() { return level; }
}
