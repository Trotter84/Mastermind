public enum KeyPeg {
    RED("\u001B[31m" + "\u001B[40m" + " ⦿ " + "\u001B[0m"),
    WHITE("\u001B[40m" + " ⦿ " + "\u001B[0m"),
    BLANK("\u001B[40m" + "   " + "\u001B[0m");

    private String color;

    private KeyPeg(String color) {
        setColor(color);
    }

    private void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

}
