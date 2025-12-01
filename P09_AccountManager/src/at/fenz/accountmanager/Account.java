package at.fenz.accountmanager;

public class Account {
    // Instanzvariablen
    private String username;
    private String password;
    private float salary;
    private boolean admin;

    // Konstruktor - wird beim Erzeugen eines Objekt der Klasse aufgerufen
    // und dient dazu, dass die Instanzvariablen mit einem Wert initialisiert werden
    public Account(String username, String password, float salary, boolean admin){
        // Kopiere die Übergabeparameter auf die Instanzvariablen
        this.username = username;
        this.password = password;
        this.salary = salary;
        this.admin = admin;
    }

    // private Variable bekommt eine public getter-Methoden
    public String getUsername(){
        return username;
    }
}
