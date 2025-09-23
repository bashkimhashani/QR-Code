public class FinalData {
    private String inputData;
    private ErrorLevel errorLevel;
    private int version;
    private Mode modeIndicator;
    private String characterCountIndicator;
    private String encodetInputData;

    public FinalData(String inputData, ErrorLevel errorLevel) {
        this.inputData = inputData.trim();
        this.errorLevel = errorLevel;
        this.modeIndicator = Mode.EfficientMode(inputData);
        this.version = CharacterCapacitiesByVME.getMostEfficientVersion(inputData.length(), errorLevel, modeIndicator);
        this.characterCountIndicator = CharacterCount.getCharacterCountIndicator(this);
        this.encodetInputData = Encode.numericModeEncoding(inputData);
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
