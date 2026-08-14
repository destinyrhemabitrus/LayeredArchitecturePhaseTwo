package ng.ourChemo;

import ng.ourChemo.controller.AuthControllers;
import ng.ourChemo.controller.DrugInventoryControllers;
import ng.ourChemo.dtos.requests.AddDrugRequest;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.LogoutUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.AddDrugResponse;
import ng.ourChemo.dtos.responses.RegisterUserResponse;

import java.util.Scanner;

public class Main {
    private static AuthControllers authControllers = new AuthControllers();
    private static DrugInventoryControllers drugInventoryControllers = new DrugInventoryControllers();

    public static void main(String[] args){
        gotoApplication();
    }

    private static void gotoApplication() {
        System.out.println("""
                Welcome to ourChemo Application
                1. Register Chemist
                2. Login
                3. Logout
                4. Add drug
                5. Exit
                """);
        Scanner scanner = new Scanner(System.in);
        int prompt = scanner.nextInt();
        switch (prompt){
            case 1:
                registerChemist(scanner);
                gotoApplication();
                break;
            case 2:
                login(scanner);
                gotoApplication();
                break;
            case 3:
                logout(scanner);
                gotoApplication();
                break;
            case 4:
                addDrug(scanner);
                gotoApplication();
                break;
            case 5:
                System.out.println("Thank you for using our service!!");
            default:
                System.out.println("Invalid selection");
                break;
        }
    }

    private static void addDrug(Scanner scanner) {
        scanner.nextLine();
        System.out.println("Enter name of Drug: ");
        String drugName = scanner.nextLine();
        System.out.println("Enter name of Brand: ");
        String drugBrand = scanner.nextLine();
        System.out.println("Enter selling price: ");
        double sellingPrice = scanner.nextDouble();
        System.out.println("Enter cost price: ");
        double costPrice = scanner.nextDouble();
        System.out.println("Enter quantity: ");
        int quantity = scanner.nextInt();

        scanner.nextLine();
        System.out.println("Enter Manufacturing date (YYYY-MM-DD): ");
        String manufactureDate = scanner.nextLine();
        System.out.println("Enter Expiry date (YYYY-MM-DD): ");
        String expiryDate = scanner.nextLine();

        AddDrugRequest addDrugRequest = new AddDrugRequest();
        addDrugRequest.setName(drugName);
        addDrugRequest.setBrand(drugBrand);
        addDrugRequest.setSellingPrice(sellingPrice);
        addDrugRequest.setCostPrice(costPrice);
        addDrugRequest.setQuantity(quantity);
        addDrugRequest.setManufacturingDate(manufactureDate);
        addDrugRequest.setExpiryDate(expiryDate);
        AddDrugResponse response = drugInventoryControllers.addDrug(addDrugRequest);
        System.out.println(response);
    }

    private static void logout(Scanner scanner) {
        scanner.nextLine();
        System.out.println("Enter username: ");
        String username = scanner.nextLine();

        LogoutUserRequest logoutUserRequest = new LogoutUserRequest();
        logoutUserRequest.setUsername(username);
        String respose = authControllers.logout(logoutUserRequest);
        System.out.println(respose);
    }

    private static void login(Scanner scanner) {
        scanner.nextLine();
        System.out.println("Enter username: ");
        String username = scanner.nextLine();
        System.out.println("Enter password: ");
        String password = scanner.nextLine();
        LoginUserRequest loginUserRequest = new LoginUserRequest();
        loginUserRequest.setUsername(username);
        loginUserRequest.setPassword(password);
        String response = authControllers.login(loginUserRequest);
        System.out.println(response);
    }

    private static void registerChemist(Scanner scanner) {
        scanner.nextLine();
        System.out.println("Enter username: ");
        String username = scanner.nextLine();
        System.out.println("Enter password: ");
        String password = scanner.nextLine();
        System.out.println("Enter full name: ");
        String fullName = scanner.nextLine();

        RegisterUserRequest registerUserRequest = new RegisterUserRequest();
        registerUserRequest.setUserName(username);
        registerUserRequest.setPassword(password);
        registerUserRequest.setFullName(fullName);
        RegisterUserResponse response = authControllers.registerChemist(registerUserRequest);
        System.out.println(response);
    }
}
