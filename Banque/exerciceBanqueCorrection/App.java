package exerciceBanqueCorrection;

import exerciceBanqueCorrection.helper.InteractiveShell;
import exerciceBanqueCorrection.service.BankService;

public class App {
    static void main(String[] args) {
        BankService.initializeUsers();
        InteractiveShell.loadAuthInterface();
    }
}
//