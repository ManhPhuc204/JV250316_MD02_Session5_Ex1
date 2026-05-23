package Ex1;

import java.util.Scanner;

public class checkEmail {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập Email: ");
        String email = sc.nextLine().trim();

        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";

        if (email.matches(regex)){
            System.out.println("Email hợp lệ !");
        } else {
            System.out.println("Email không hợp lệ !");
        }
    }
}
