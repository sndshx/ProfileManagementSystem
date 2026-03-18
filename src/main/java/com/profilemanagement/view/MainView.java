package com.profilemanagement.view;

import com.profilemanagement.controller.UserController;
import com.profilemanagement.model.User;

import java.util.List;
import java.util.Scanner;

public class MainView {

    public void startProgram() {
        Scanner scanner = new Scanner(System.in);
        UserController controller = new UserController();
        int choice;

        do {
            System.out.println("\n===== Profile Management System =====");
            System.out.println("1. Add User Profile");
            System.out.println("2. View All Users");
            System.out.println("3. View My Profile (by ID)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();

                    boolean added = controller.addUser(name, email, password);
                    if (added) {
                        System.out.println("User profile added successfully.");
                    } else {
                        System.out.println("Failed to add user profile.");
                    }
                    break;

                case 2:
                    List<User> users = controller.getAllUsers();
                    if (users.isEmpty()) {
                        System.out.println("No user profiles found.");
                    } else {
                        System.out.println("\n--- All User Profiles ---");
                        for (User user : users) {
                            System.out.println("ID: " + user.getId());
                            System.out.println("Name: " + user.getName());
                            System.out.println("Email: " + user.getEmail());
                            System.out.println("Password: " + user.getPassword());
                            System.out.println("-------------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter user ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    User user = controller.getUserById(id);
                    if (user == null) {
                        System.out.println("User not found.");
                    } else {
                        System.out.println("\n--- My Profile ---");
                        System.out.println("ID: " + user.getId());
                        System.out.println("Name: " + user.getName());
                        System.out.println("Email: " + user.getEmail());
                        System.out.println("Password: " + user.getPassword());
                    }
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        scanner.close();
    }
}