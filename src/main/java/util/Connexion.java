
package main.java.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {

    private static final String URL = "jdbc:mysql://localhost:3306/patient";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() {
        try {
            // Charger explicitement le pilote MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connexion = DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
            );

            System.out.println("Connexion réussie !");
            return connexion;

        } catch (ClassNotFoundException e) {
            System.out.println("Pilote MySQL introuvable !");
            e.printStackTrace();
            throw new RuntimeException(e);

        } catch (SQLException e) {
            System.out.println("Erreur de connexion MySQL !");
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
