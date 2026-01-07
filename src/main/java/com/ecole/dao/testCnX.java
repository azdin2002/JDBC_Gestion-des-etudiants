package com.ecole.dao;

import java.sql.Connection;

public class testCnX {

	public static void main(String[] args) {
		Connection conn = SingletonConnection.getConnection();

        if (conn != null) {
            System.out.println("Connexion à la base de données OK");
        } else {
            System.out.println("Échec de la connexion");
        }

	}

}
