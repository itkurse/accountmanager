package at.fenz.accountmanager;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AccountManagerBL {

    // Instanzvariablen
    private Scanner scanner = new Scanner(System.in);

    // Liste von Objekten der Klasse Account
    private List<Account> accounts = new ArrayList<>();

    public void mainMenu(){

        while(true){
            System.out.println("1: Registrieren 2: Login");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
            }
        }

    }

    private void register(){
        System.out.println("Username eingeben: ");
        String username = scanner.nextLine();
        System.out.println("Passwort eingeben: ");
        String password = scanner.nextLine();
        System.out.println("Gehalt eingeben: ");
        float salary = scanner.nextFloat();
        scanner.nextLine();
        boolean admin = false;

        // Erzeuge mit den vier Eingaben ein Objekt der Klasse Account
        Account account = new Account(username, password, salary, admin);

        // füge das Objekt in der Liste ein
        accounts.add(account);

        System.out.printf("Account gespeichert. Gesamt: %d%n", accounts.size());
    }

    private void login(){

    }

}
