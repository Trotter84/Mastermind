public enum CodePeg {
    RED("\u001B[31m"),
    BLUE("\u001B[34m"),
    GREEN("\u001B[32m"),
    PURPLE("\u001B[35m"),
    CYAN("\u001B[36m"),
    YELLOW("\u001B[33m");

    private String color;

    private CodePeg(String color) {
        setColor(color);
    }

    private void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color + "\u001B[40m" + " ● " + "\u001B[0m";
    }
}
