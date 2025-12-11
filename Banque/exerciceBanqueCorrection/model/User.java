package exerciceBanqueCorrection.model;

public class User {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Account account;

    public User(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.account = new Account();
    }

    public String getFirstName() {return firstName;}

    public String getLastName() {return lastName;}

    public String getEmail() {return email;}

    public String getPassword() {return password;}

    public Account getAccount() {return account;}
}
