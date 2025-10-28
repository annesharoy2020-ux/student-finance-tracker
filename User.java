public class User {
    private String name;
    private String email;
    private String password;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public boolean login(String enteredEmail, String enteredPass) {
        return this.email.equalsIgnoreCase(enteredEmail) && this.password.equals(enteredPass);
    }

    public void setPassword(String newPassword) {
        this.password = newPassword;
    }

    public void displayProfile() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }
}
