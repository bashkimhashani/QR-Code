public enum ErrorLevel {
    L("L", 0),
    M("M", 1),
    Q("Q", 2),
    H("H", 3);

    private final String level;
    private final int index;

    ErrorLevel(String level, int index) {
        this.level = level;
        this.index = index;
    }

    public String getLevel() {
        return level;
    }

    public int GetVersionIndex() {
        return index;
    }
}
