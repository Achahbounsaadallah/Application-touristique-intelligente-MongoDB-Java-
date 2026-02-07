package com.example.model.DAO;

import com.example.model.User;
import com.example.model.DatabaseConnectionProvider;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.model.Aggregates;
import com.mongodb.client.model.Sorts;
import org.bson.conversions.Bson;



import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class UserDao {
    private final MongoCollection<User> collection;
    public UserDao() {
        //MongoClient client = MongoConfig.getClient();
        MongoClient client = DatabaseConnectionProvider.getClient();
        // Nom de la base et collection
        MongoDatabase db = client.getDatabase("apptouristique");
        this.collection = db.getCollection("users", User.class);
    }
    // CREATE
    public void insert(User user) {
        collection.insertOne(user);
    }
    // READ
    public User findById(String id) {
        return collection.find(Filters.eq("_id", id)).first();
    }
    // UPDATE
    public void updateEmail(String id, String newEmail) {
        collection.updateOne(Filters.eq("_id", id), Updates.set("email", newEmail));
    }
    public void update(User user) {
        collection.updateOne(
        Filters.eq("_id", user.getId()),
        Updates.combine(
        Updates.set("username", user.getUsername()),
        Updates.set("email", user.getEmail()),
        Updates.set("age", user.getAge())));
    }
    // DELETE
    public void delete(String id) {
        collection.deleteOne(Filters.eq("_id", id));
    }
    // Prepared Query via Filters
    public List<User> findUsersByAgeRange(int minAge, int maxAge) {
        return collection.find(
        Filters.and(
        Filters.gte("age", minAge),
        Filters.lte("age", maxAge)
        )
        ).into(new ArrayList<>());
    }
    // Prepared Query for Updates
    public void updateUserName(String id, String newName) {
        collection.updateOne(
        Filters.eq("_id", id),
        Updates.set("name", newName)
        );
    }
    // Aggregation Pipeline Example
    public List<User> findByAgeAndName(int minAge, String prefix) {
        List<Bson> pipeline = Arrays.asList(
        Aggregates.match(Filters.gte("age", minAge)),
        Aggregates.match(Filters.regex("username", "^" + prefix)),
        Aggregates.sort(Sorts.ascending("username"))
        );
            return collection.aggregate(pipeline).into(new ArrayList<>());
    }
}