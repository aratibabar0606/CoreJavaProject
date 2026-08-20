package Polymorphism;

class Login {

    // Login using Username and Password
    public void login(String username, String password) {
        System.out.println("Login using Username and Password");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }

    // Login using Mobile Number and OTP
    public void login(long mobileNumber, int otp) {
        System.out.println("Login using Mobile Number and OTP");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("OTP: " + otp);

    }

    // Login using Email and Password
    public void login(String email, String password, boolean emailLogin) {
        System.out.println("Login using Email and Password");
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }
}


public class LoginDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Login obj = new Login();

        obj.login("john123", "pass123");
        obj.login(9876543210L, 123456);
        obj.login("john@gmail.com", "gmail123", true);

	}

}
