package com.hmss;

import com.hms.exception.AuthenticationException;
import com.hms.model.User;
import com.hms.service.AppointmentService;
import com.hms.service.AuthService;
import com.hms.ui.MenuService;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Redirect output to console + file SAFELY
        try {
            PrintStream fileOut = new PrintStream(new FileOutputStream("output.txt"));
            PrintStream consoleOut = System.out;

            System.setOut(new PrintStream(
                    new MultiOutputStream(consoleOut, fileOut),
                    true
            ));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        // Shared services
        AppointmentService appointmentService = new AppointmentService();
        MenuService menu = new MenuService(appointmentService);
        AuthService auth = new AuthService();

        // ================= ROLE SELECTION =================
        System.out.println("Select Role:");
        System.out.println("1. Admin");
        System.out.println("2. Receptionist");
        System.out.println("3. Doctor");

        int roleChoice = -1;
        while (true) {
            System.out.print("Enter choice: ");
            try {
                roleChoice = Integer.parseInt(sc.nextLine());
                if (roleChoice >= 1 && roleChoice <= 3) break;
                System.out.println("Invalid choice. Try again.");
            } catch (NumberFormatException e) {
                System.out.println("Enter a number only.");
            }
        }

        String defaultUsername =
                roleChoice == 1 ? "admin" :
                roleChoice == 2 ? "rec1" : "doc1";

        // ================= LOGIN =================
        System.out.print("Username (press Enter to use default): ");
        String username = sc.nextLine();
        if (username.isBlank()) username = defaultUsername;

        System.out.print("Password: ");
        String password = sc.nextLine();

        try {
            User user = auth.login(username, password);
            System.out.println("\nWelcome " + user.getName());
            menu.showMenu(user);
        } catch (AuthenticationException e) {
            System.out.println("\nInvalid Credentials");
        }

        System.out.println("\n✅ Program finished. Check output.txt for saved output.");
    }
}
