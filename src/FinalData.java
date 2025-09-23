public class FinalData {
    private String inputData;
    private ErrorLevel errorLevel;
    private Mode modeIndicator;
    private int version;

    private String characterCountIndicator;

    public FinalData(String inputData, ErrorLevel errorLevel) {
        this.inputData = inputData;
        this.errorLevel = errorLevel;
        this.modeIndicator = Mode.EfficientMode(inputData);
        this.version = CharacterCapacitiesByVME.getMostEfficientVersion(inputData.length(), errorLevel, modeIndicator);
    }

    public String getInputData() {
        return inputData;
    }

    public ErrorLevel getErrorLevel() {
        return errorLevel;
    }

    public int getVersion() {
        return version;
    }

    public Mode getModeIndicator() {
        return modeIndicator;
    }

    public String getCharacterCountIndicator() {
        return characterCountIndicator;
    }

    public void setInputData(String inputData) {
        this.inputData = inputData;
    }

    public void setErrorLevel(ErrorLevel errorLevel) {
        this.errorLevel = errorLevel;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public void setModeIndicator(Mode modeIndicator) {
        this.modeIndicator = modeIndicator;
    }

    public void setCharacterCountIndicator(String characterCountIndicator) {
        this.characterCountIndicator = characterCountIndicator;
    }
}
