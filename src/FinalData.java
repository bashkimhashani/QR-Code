public class FinalData {
    private String inputData;
    private ErrorLevel errorLevel;
    private int version;

    // the bit String needet in final QR code
    private Mode modeIndicator;
    private String characterCountIndicator;
    private String encodedInputData;

    private StringBuilder finalRawDataBits;



    public FinalData(String inputData, ErrorLevel errorLevel) {
        this.inputData = inputData.trim();
        this.errorLevel = errorLevel;
        this.modeIndicator = Mode.EfficientMode(inputData);
        this.version = CharacterCapacitiesByVME.getMostEfficientVersion(inputData.length(), errorLevel, modeIndicator);
        this.characterCountIndicator = CharacterCount.getCharacterCountIndicator(this);
        this.encodedInputData = Encode.encodeBasedOnModeIndicator(inputData, modeIndicator);
        this.finalRawDataBits = FinalDataFormatClass.setRightPadding(this);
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

    public String getEncodedInputData() {
        return encodedInputData;
    }

    public StringBuilder getFinalRawDataBits() {
        return finalRawDataBits;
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

    public void setEncodedInputData(String encodedInputData) {
        this.encodedInputData = encodedInputData;
    }

    public void setFinalRawDataBits(StringBuilder finalRawDataBits) {
        this.finalRawDataBits = finalRawDataBits;
    }
}
