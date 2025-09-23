public class CharacterCount {
    private static int[][] CharacterCountIndicatorLength = {
            {10, 9, 8, 8},
            {12, 11, 16 , 10},
            {14, 13, 16, 12}
    };

    public static String getCharacterCountIndicator(FinalData data) {
        int dataLength = data.getInputData().length();
        String binaryDataLength = Integer.toBinaryString(dataLength);

        int numOfPadding = getCharacterCountIndicatorLength(data);

        for(int i = binaryDataLength.length(); i >= numOfPadding; i++) {
            binaryDataLength = "0" + binaryDataLength;
        }

        return binaryDataLength;
    }

    public static int getCharacterCountIndicatorLength(FinalData data) {
        int versionIndex = data.getVersion();
        int modeIndex = data.getModeIndicator().getIndex();

        if(versionIndex >= 1 && versionIndex <= 9) {
            return CharacterCountIndicatorLength[0][modeIndex];
        }else if(versionIndex >= 10 && versionIndex <= 26) {
            return CharacterCountIndicatorLength[1][modeIndex];
        }else {
            return CharacterCountIndicatorLength[2][modeIndex];
        }

    }
}
