package com.example.model;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.codecs.configuration.CodecRegistry;
import static org.bson.codecs.configuration.CodecRegistries.fromProviders;
import static org.bson.codecs.configuration.CodecRegistries.fromRegistries;
import org.bson.codecs.pojo.PojoCodecProvider;

public class DatabaseConnectionProvider {
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "apptouristique";
    private static MongoClient client;

    // Singleton - un seul client pour toute l’application
    public static MongoClient getClient() {
        if (client == null) {
            // Configuration du serveur MongoDB (URI + options)
            ConnectionString connectionString = new ConnectionString(CONNECTION_STRING);

            PojoCodecProvider pojoCodecProvider = PojoCodecProvider.builder()
                    .automatic(true) // active la détection automatique des POJO
                    .build();

            CodecRegistry codecRegistry = fromRegistries(
                    MongoClientSettings.getDefaultCodecRegistry(),
                    fromProviders(pojoCodecProvider)
            );

            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(connectionString)
                    .codecRegistry(codecRegistry)
                    .build();

            client = MongoClients.create(settings);
        }
        return client;
    }

    public static MongoDatabase getDatabase() {
        return getClient().getDatabase(DATABASE_NAME);
    }
}

