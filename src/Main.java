//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String input = "123456789";
        ErrorLevel EClevel = ErrorLevel.Q;

        FinalData qrCodeTest = new FinalData(input, EClevel);

        System.out.println("Input Data: " + qrCodeTest.getInputData());
        System.out.println("Error Correction Level: " + qrCodeTest.getErrorLevel());
        System.out.println("Version: " +qrCodeTest.getVersion());
        System.out.println("Mode Indicator: " + qrCodeTest.getModeIndicator().getModeIndicator());
        System.out.println("Character Count Indicator: " + qrCodeTest.getCharacterCountIndicator());
        System.out.println("Encoded Input Data: " + qrCodeTest.getEncodedInputData());
        System.out.println("Final Raw Bit Data: " + qrCodeTest.getFinalRawDataBits().toString());


        String input2 = "HELLO WORLD";
        ErrorLevel EClevel2 = ErrorLevel.L;

        FinalData qrCodeTest2 = new FinalData(input2, EClevel2);

        System.out.println("\n\nInput Data: " + qrCodeTest2.getInputData());
        System.out.println("Error Correction Level: " + qrCodeTest2.getErrorLevel());
        System.out.println("Version: " +qrCodeTest2.getVersion());
        System.out.println("Mode Indicator: " + qrCodeTest2.getModeIndicator().getModeIndicator());
        System.out.println("Character Count Indicator: " + qrCodeTest2.getCharacterCountIndicator());
        System.out.println("Encoded Input Data: " + qrCodeTest2.getEncodedInputData());
        System.out.println("Final Raw Bit Data: " + qrCodeTest2.getFinalRawDataBits().toString());

        String input3 = "HELLO WORLD";
        ErrorLevel EClevel3 = ErrorLevel.Q;

        FinalData qrCodeTest3 = new FinalData(input3, EClevel3);

        System.out.println("\n\nInput Data: " + qrCodeTest3.getInputData());
        System.out.println("Error Correction Level: " + qrCodeTest3.getErrorLevel());
        System.out.println("Version: " +qrCodeTest3.getVersion());
        System.out.println("Mode Indicator: " + qrCodeTest3.getModeIndicator().getModeIndicator());
        System.out.println("Character Count Indicator: " + qrCodeTest3.getCharacterCountIndicator());
        System.out.println("Encoded Input Data: " + qrCodeTest3.getEncodedInputData());
        System.out.println("Final Raw Bit Data: " + qrCodeTest3.getFinalRawDataBits().toString());
    }
}