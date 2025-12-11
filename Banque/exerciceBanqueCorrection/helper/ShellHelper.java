package exerciceBanqueCorrection.helper;

import java.util.Scanner;
import java.util.logging.Logger;

public class ShellHelper {

    private static final Logger LOGGER = Logger.getLogger(ShellHelper.class.getName());
    public static final int INVALID_OPTION = -1;
    private static Scanner scanner = new Scanner(System.in);


    public static int readOption() {

        try{
            return Integer.parseInt(scanner.nextLine());
//            return scanner.nextLine();
        } catch (NumberFormatException exception) {
            LOGGER.warning(
                    ()->String.format("Error reading entry: [%s]", exception.getMessage())
            );
            return INVALID_OPTION;
        }
    }

    public static String readEntry() {
        return String.valueOf(scanner.nextLine());
    }

    public static double readDoubleEntry() {
        return Double.parseDouble(scanner.nextLine());
    }
}
