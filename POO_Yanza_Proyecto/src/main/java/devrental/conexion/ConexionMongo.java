/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package devrental.conexion;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionMongo {

    private static MongoClient mongoClient;
    private static MongoDatabase database;

    public static MongoDatabase conectar() {
        try {
            // Conecta al servidor local (puedes cambiar la URL)
            mongoClient = MongoClients.create("mongodb://localhost:27017");
            
            // Nombre de la base de datos
            database = mongoClient.getDatabase("rentaldb");
            
            System.out.println("Conexión exitosa a MongoDB (Driver moderno)");
        } catch (Exception e) {
            System.err.println("Error al conectar con MongoDB: " + e.getMessage());
        }
        return database;
    }

    public static void cerrarConexion() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("Conexión cerrada.");
        }
    }

    public static MongoDatabase getDatabase() {
        if (database == null) {
            conectar();
        }
        return database;
    }
}
