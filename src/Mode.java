public enum Mode {
    NUMERIC("0001", 0),
    ALPHANUMERIC("0010", 1),
    BINARY("0100", 2),
    KANJI("1000", 3);

    private final String mode;
    private final int index;

    Mode(String mode, int index) {
        this.mode = mode;
        this.index = index;
    }

    public static String EfficientMode(String input) {
        String mode = "";
        if(input.matches("\\d+")){
            mode = "0000";
        }else if(input.matches("[0-9A-Z $%*+\\-./:]+")) {
            mode = "0001";
        }else if(!input.matches("[0-9A-Z $%*+\\-./:]+") && input.matches("[\\x20-\\x7E]+")) {
            mode = "0010";
        }

        return mode;
    }

    public int getIndex() {
        return index;
    }
}
