package exerciceBanqueCorrection.helper;

import exerciceBanqueCorrection.service.BankService;

import java.util.logging.Logger;

public class InteractiveShell {

    private static final Logger LOGGER = Logger.getLogger(InteractiveShell.class.getName());

    private static final String APP_NAME = "Bank Application v_1.0.0";

    private static final BankService service = new BankService();



    public static void loadAuthInterface() {

        LOGGER.info("Loading auth interface");

        boolean exit = false;

        while (!exit) {
            loadAuthMenu();
            int option = ShellHelper.readOption();

            switch (option){
                case 1:
                    service.createAccount();
                    break;
                case 2:
                    service.connectAccount();
                break;
                case 3:
                    LOGGER.info("Exiting application");
                    System.out.println("Thank you for trusting us!!!");
                    exit = true;
                break;
                default:
                    LOGGER.warning("Invalid option " + option);
            }
        }
    }

    public static void loadAccountInterface() {

        LOGGER.info("Loading account interface");

        boolean exit = false;

        while (!exit) {
            loadAccountMenu();
            int option = ShellHelper.readOption();

            switch (option){
                case 1:
                    service.showBalance();
                    break;
                case 2:
                    service.creditAccount();
                    break;
                case 3:
                    service.sendMoney();
                    break;
                case 4:
                    service.logout();
                    LOGGER.info("Exiting from account");
                    System.out.println("Session closed successfully!!!");
                    exit = true;
                    break;
                default:
                    LOGGER.warning("Invalid option " + option);
            }
        }
    }

    public static void loadAccountMenu() {
        System.out.println("---------------------------------");
        LOGGER.info("Loading account menu");
        System.out.print(">");
        System.out.println(" 1.Account Balance");
        System.out.print(">");
        System.out.println(" 2.Credit Account");
        System.out.print(">");
        System.out.println(" 3.Send Money");
        System.out.print(">");
        System.out.println(" 4.Disconnect");
    }

    private static void loadAuthMenu() {
        System.out.println("---------------------------------");
        LOGGER.info("Loading auth menu");
        System.out.print(">");
        System.out.println(" 1.Create a account");
        System.out.print(">");
        System.out.println(" 2.Connect to account");
        System.out.print(">");
        System.out.println(" 3.Exit");
    }
}
