package org.hei;


import java.sql.*;



public class Main {
    public static void main(String[] args) throws Exception {
        String url  = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String pass = "lukadoncic";

        try (Connection c = DriverManager.getConnection(url, user, pass)) {
            System.out.println("Connexion PostgreSQL réussie !");
            try (var st = c.createStatement();
                 var rs = st.executeQuery("SELECT version()")) {
                if (rs.next()) System.out.println("Version : " + rs.getString(1));
            }
            System.out.println("Exercice JDBC terminé ");
        }
    }
}