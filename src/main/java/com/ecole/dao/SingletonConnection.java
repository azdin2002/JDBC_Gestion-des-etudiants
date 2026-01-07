package com.ecole.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class SingletonConnection {

    private static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                String url = "jdbc:mysql://localhost:3306/ecole";
                String user = "root";
                String password = "mysql";

                connection = DriverManager.getConnection(url, user, password);

                System.out.println("Connexion établie avec succès");
            } catch (Exception e) {
                System.out.println("Erreur de connexion");
                e.printStackTrace();
            }
        }
        return connection;
    }
}
