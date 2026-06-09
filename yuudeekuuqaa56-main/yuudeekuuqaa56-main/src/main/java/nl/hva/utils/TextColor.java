package nl.hva.utils;

public enum TextColor {
    GREEN("\u001B[32m"),
    RED("\u001B[31m"),
    CYAN("\u001B[36m"),
    YELLOW("\u001B[33m"),
    MAGENTA("\u001B[35m"),
    BLUE("\u001B[34m"),
    RESET("\u001B[0m");

    private final String code;

    TextColor(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
