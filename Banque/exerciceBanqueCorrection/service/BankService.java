package exerciceBanqueCorrection.service;

import exerciceBanqueCorrection.helper.InteractiveShell;
import exerciceBanqueCorrection.helper.ShellHelper;
import exerciceBanqueCorrection.model.User;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class BankService {

    private static final Logger LOGGER = Logger.getLogger(BankService.class.getName());
    private static Map<String, User> users = new HashMap<>();
    private User loggedUser = null;

    public static void initializeUsers(){
        users.put("admin@ex.com", new User("admin", "admin", "admin@ex.com", "password"));
        users.put("test@ex.com", new User("test", "test", "test@ex.com", "password"));
    }

    public void createAccount() {
//        name
        System.out.println("Please enter your first name: ");
        String firstName = ShellHelper.readEntry();
//        lastname
        System.out.println("Please enter your lastname: ");
        String lastName = getEntryEmail();
//        email
        String email = ShellHelper.readEntry();
//        password
        System.out.println("Please enter your password: ");
        String password = ShellHelper.readEntry();

        User user = new User(firstName, lastName, email, password);
        registerUser(user);
    }

    private String getEntryEmail() {
        String email;
        while (true) {
            System.out.println("Please enter your email address: ");
            email = ShellHelper.readEntry();
            if (isEmailValid(email)) {
                email = formedEmail(email);
                break;
            }
            System.out.println("Invalid email address. \n Email must contain '@' and '.'. Ex: exemple@exemple.com");
        }
        return email;
    }

    private String formedEmail(String email) {
        return email.trim().toLowerCase();
    }

    private boolean isEmailValid(String email) {
        return email.contains("@") && email.contains(".");
    }

    public void connectAccount() {
        //email
        System.out.println("Please enter your email address: ");
        String email = ShellHelper.readEntry();
        //password
        System.out.println("Please enter your password: ");
        String password = ShellHelper.readEntry();

        loggedUser = loginUser(email, password);
        if (loggedUser != null) {
            LOGGER.info("User connected successfully");
            System.out.println("Welcome back " + loggedUser.getFirstName() + " " + loggedUser.getLastName());
            System.out.println("---------------------------------");
            InteractiveShell.loadAccountInterface();

        }

    }


    private User loginUser(String email, String password) {
        if (!isUserRegistered(email)) {
            LOGGER.warning("Invalid or not existent email and password");//meme msg pour pas savoir lequel est faux si intrusion
            return null;
        }
        User user = findUserByEmail(email);
        if (!user.getPassword().equals(password)) {
            LOGGER.warning("Invalid or not existent email and password");
            return null;
        }
        return user;
    }

    private User findUserByEmail(String email) {
        return users.get(email);
    }

    private void registerUser(User user) {
        if (isUserRegistered(user.getEmail())) {
            LOGGER.warning("This email address " + user.getEmail() + "  is already in use");
        }
        users.put(user.getEmail(), user);
        LOGGER.info("User with email: " + user.getEmail() + " has been registered successfully.");
    }

    private boolean isUserRegistered(String email) {
        return users.containsKey(email);
    }


    public void showBalance() {
        BigDecimal balance = loggedUser.getAccount().getBalance();
        System.out.printf("Your actual balance is: [$ %.2f]", balance);
    }

    public void creditAccount() {
        System.out.println("Please enter the amount you would like to deposit: ");
        double amount = ShellHelper.readDoubleEntry();
        loggedUser.getAccount().deposit(amount);
        System.out.println("Deposited "+ amount + " to the account successfully");
        System.out.println();
        showBalance();

    }

    public void sendMoney() {
        String userMail = loggedUser.getEmail();
        System.out.println("Please enter the email address you would like to transfer:  ");
        String receiverEmail = ShellHelper.readEntry();
        System.out.println("Please enter the amount you would like to transfer:");
        double amount = ShellHelper.readDoubleEntry();
        boolean success = transfertMoney(userMail, receiverEmail, amount);
        if(success) {
            System.out.println("Your transaction has been transferred successfully");
        }
        showBalance();
    }

    private boolean transfertMoney(String fromEmail, String toEmail, double amount) {
        if (!isUserRegistered(toEmail)){
            LOGGER.warning("User with email: " + toEmail + " doesn't exist");
            return false;
        }
        User fromUser = findUserByEmail(fromEmail);
        User toUser = findUserByEmail(toEmail);
        if (fromUser.getAccount().withdraw(amount)) {
            toUser.getAccount().deposit(amount);

            return true;
        }
        LOGGER.warning("You don't have enough money to transfer");

        return false;
    }

    public void logout() {
        loggedUser = null;
    }
}


