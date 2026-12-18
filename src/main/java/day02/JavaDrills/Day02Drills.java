package day02.JavaDrills;

public class Day02Drills {

    public static void login(String username, String password) {
        System.out.println("Logging in with Password for " + username);
    }

    public static void login(String username, String password, int otp) {
        System.out.println("Logging in with 2FA OTP for " + username);
    }

    public static void main(String[] args) {
        login("Tyson", "pass123");
        login("mike", "pass1234", 1234);
    }

}

