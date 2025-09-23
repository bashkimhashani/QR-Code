public enum Mode {
    NUMERIC("0001", 0),
    ALPHANUMERIC("0010", 1),
    BINARY("0100", 2),
    KANJI("1000", 3);

    private final String modeIndicator;
    private final int index;

    Mode(String modeIndicator, int index) {
        this.modeIndicator = modeIndicator;
        this.index = index;
    }

    public static Mode EfficientMode(String input) {
        if(input.matches("\\d+")){
            return NUMERIC;
        }else if(input.matches("[0-9A-Z $%*+\\-./:]+")) {
            return ALPHANUMERIC;
        }else if(!input.matches("[0-9A-Z $%*+\\-./:]+") && input.matches("[\\x20-\\x7E]+")) {
            return BINARY;
        }else {
            return KANJI;
        }
    }

    public int getIndex() {
        return index;
    }

    public String getModeIndicator() {
        return modeIndicator;
    }
}
