public class FinalDataFormatClass {
    private static int[][] TotalNumberOfDataCodewordsForVersionAndECL = {
            {19, 16, 13, 9},
            {34, 28, 22, 16},
            {55, 44, 34, 26},
            {80, 64, 48, 36},
            {108, 86, 62, 46},
            {136, 108, 76, 60},
            {156, 124, 88, 66},
            {194, 154, 110, 86},
            {232, 182, 132, 100},
            {274, 216, 154, 122},
            {324, 254, 180, 140},
            {370, 290, 206, 158},
            {428, 334, 244, 180},
            {461, 265, 261, 197},
            {523, 415, 295, 223},
            {589, 453, 325, 253},
            {647, 507, 367, 283},
            {721, 563, 397, 313},
            {795, 627, 445, 341},
            {861, 669, 485, 285},
            {932, 714, 512, 406},
            {1006, 782, 568, 442},
            {1094, 860, 614, 446},
            {1174, 914, 664, 514},
            {1276, 1000, 718, 538},
            {1370, 1062, 754, 596},
            {1468, 1128, 808, 628},
            {1531, 1193, 871, 661},
            {1631, 1267, 911, 701},
            {1735, 1373, 985, 745},
            {1843, 1455, 1033, 793},
            {1955, 1541, 1115, 845},
            {2071, 1631, 1171, 901},
            {2191, 1725, 1231, 961},
            {2306, 1812, 1286, 986},
            {2434, 1914, 1354, 1054},
            {2566, 1992, 1426, 1096},
            {2702, 2102, 1502, 1142},
            {2812, 2216, 1582, 1222},
            {2956, 2334, 1666, 1276},
    };

    public static StringBuilder setRightPadding(FinalData data) {
        StringBuilder result = new StringBuilder();
        result.append(data.getModeIndicator().getModeIndicator());
        result.append(data.getCharacterCountIndicator());
        result.append(data.getEncodedInputData());

        int numberOfRequiredBits = 8 * TotalNumberOfDataCodewordsForVersionAndECL[data.getVersion() - 1][data.getErrorLevel().getIndex()];
        int lengthOfData = data.getModeIndicator().getModeIndicator().length() + data.getCharacterCountIndicator().length() + data.getEncodedInputData().length();

        if(numberOfRequiredBits > lengthOfData) {

            if(lengthOfData + 4 > numberOfRequiredBits) {
                for(int i = 0; i < numberOfRequiredBits - lengthOfData; i++) {
                    result.append("0");
                }
            }else {
                result.append("0000");
            }

            if(result.toString().length() != numberOfRequiredBits) {

                if(result.toString().length() % 8 != 0) {
                    int n = 8 - (result.toString().length() % 8);
                    for(int i = 0; i < n; i++) {
                        result.append("0");
                    }
                }
            }

            if(result.toString().length() != numberOfRequiredBits) {
                int timesToPad = (numberOfRequiredBits - result.toString().length()) / 8;

                for(int i = 1; i <= timesToPad; i++) {
                    if(i % 2 == 1) {
                        result.append("11101100");
                    }else {
                        result.append("00010001");
                    }
                }
            }

        }

        return result;
    }
}
