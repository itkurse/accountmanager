package at.fenz.accountmanager;

public class AccountManagerMain {

    public static void main(String[] args){
        // erzeuge ein Objekt der Klasse AccountManagerBL
        AccountManagerBL bl = new AccountManagerBL();
        // Rufe im Objekt die mainMenu() Methode auf (der Punkt-Operator geht ins Objekt)
        bl.mainMenu();
    }

}
