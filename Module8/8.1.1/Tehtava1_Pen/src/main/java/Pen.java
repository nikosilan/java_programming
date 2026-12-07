public class Pen {
    public enum Color {
        RED("red"), GREEN("green"), BLUE("blue");

        private final String color;

        Color(String color) {
            this.color = color;
        }

        @Override
        public String toString() {
            return color;
        }
    }

    private Color color;
    private boolean capOn;

    public Pen() {
        this(Color.RED);
    }

    public Pen(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        this.color = color;
        this.capOn = true;
    }

    public void capOff() {
        capOn = false;
    }

    public void capOn() {
        capOn = true;
    }

    public void changeColor(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        this.color = color;
    }

    public String draw() {
        return capOn ? "" : "Drawing " + color;
    }
}
