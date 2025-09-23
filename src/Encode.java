import java.util.HashMap;
import java.util.Map;

public class Encode {
    public static String encodeBasedOnModeIndicator(String input, Mode mode) {
        if(mode.equals(Mode.NUMERIC)) {
            return numericModeEncoding(input);
        } else if(mode.equals(Mode.ALPHANUMERIC)){
            return alphanumericModeEncoding(input);
        } else if(mode.equals(Mode.BYTE)) {
            return byteModeEncoding(input);
        }else {
            return "";
        }
    }

    public static String numericModeEncoding(String input) {
        int paddingNeeded = input.length() % 3;

        String inputData = paddingNeeded == 1 ? input + "  " : input + " ";

        StringBuilder numericModeEncodingStringBuilder = new StringBuilder();

        for (int i = 0; i < inputData.length(); i = i + 3) {
            numericModeEncodingStringBuilder.append(inputData, i, i + 3);
        }

        return numericModeEncodingStringBuilder.toString();
    }

    public static String customBinaryEncode(String number) {
        String numberTrimmed = number.trim();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < numberTrimmed.length(); i += 3) {
            String group;
            if (i + 3 <= numberTrimmed.length()) {
                group = numberTrimmed.substring(i, i + 3);
            } else {
                group = numberTrimmed.substring(i); // last group
            }

            int decimalValue = Integer.parseInt(group);
            String binary = "";

            if (group.length() == 3) {
                binary = String.format("%10s", Integer.toBinaryString(decimalValue)).replace(' ', '0');
            } else if (group.length() == 2 || group.startsWith("0")) {
                binary = String.format("%7s", Integer.toBinaryString(decimalValue)).replace(' ', '0');
            } else { // 1 digit
                binary = String.format("%4s", Integer.toBinaryString(decimalValue)).replace(' ', '0');
            }

            result.append(binary);
        }

        return result.toString();
    }

    public static String alphanumericModeEncoding(String input) {
        Map<Character, Integer> charMap = new HashMap<>();

        // Digits
        charMap.put('0', 0);
        charMap.put('1', 1);
        charMap.put('2', 2);
        charMap.put('3', 3);
        charMap.put('4', 4);
        charMap.put('5', 5);
        charMap.put('6', 6);
        charMap.put('7', 7);
        charMap.put('8', 8);
        charMap.put('9', 9);

        // Letters
        charMap.put('A', 10);
        charMap.put('B', 11);
        charMap.put('C', 12);
        charMap.put('D', 13);
        charMap.put('E', 14);
        charMap.put('F', 15);
        charMap.put('G', 16);
        charMap.put('H', 17);
        charMap.put('I', 18);
        charMap.put('J', 19);
        charMap.put('K', 20);
        charMap.put('L', 21);
        charMap.put('M', 22);
        charMap.put('N', 23);
        charMap.put('O', 24);
        charMap.put('P', 25);
        charMap.put('Q', 26);
        charMap.put('R', 27);
        charMap.put('S', 28);
        charMap.put('T', 29);
        charMap.put('U', 30);
        charMap.put('V', 31);
        charMap.put('W', 32);
        charMap.put('X', 33);
        charMap.put('Y', 34);
        charMap.put('Z', 35);

        // Special characters
        charMap.put(' ', 36);  // space
        charMap.put('$', 37);
        charMap.put('%', 38);
        charMap.put('*', 39);
        charMap.put('+', 40);
        charMap.put('-', 41);
        charMap.put('.', 42);
        charMap.put('/', 43);
        charMap.put(':', 44);

        boolean isOddLength = input.length() % 2 == 1;
        int target = input.length() - input.length() % 2;
        StringBuilder result = new StringBuilder();

        for(int i = 0; i < target; i+=2) {
            int total = ((45 * charMap.get(input.charAt(i))) + charMap.get(input.charAt(i + 1)));
            String totalToBinaryStr = Integer.toBinaryString(total);
            int n = totalToBinaryStr.length();

            for(int j = n; j < 11; j++) {
                totalToBinaryStr = "0" + totalToBinaryStr;
            }
            result.append(totalToBinaryStr);
        }

        if(isOddLength) {
            String binaryStr = Integer.toBinaryString(charMap.get(input.charAt(target)));
            int m = binaryStr.length();

            for(int k = m; k < 6; k++) {
                binaryStr = "0" + binaryStr;
            }
            result.append(binaryStr);
        }

        return result.toString();
    }

    public static String byteModeEncoding(String input) {
        StringBuilder result = new StringBuilder();

        for(char c : input.toCharArray()) {
            result.append(String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0'));
        }

        return result.toString();
    }
}
