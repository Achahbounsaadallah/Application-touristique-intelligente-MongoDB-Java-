package com.example.model.DAO;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import com.example.model.DatabaseConnectionProvider;
import com.example.model.User;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;

public class UserDaoImpl implements UserDao2 {
    private final MongoCollection<Document> collection;
    public UserDaoImpl() {
        MongoDatabase db = DatabaseConnectionProvider.getDatabase();
        this.collection = db.getCollection("users");
    }
    private Document toDocument(User u) {
    return new Document("_id", u.getId())
    .append("username", u.getUsername())
    .append("email", u.getEmail())
    .append("age", u.getAge());
    }
    private User fromDocument(Document d) {
        if (d == null) return null;
        return new User(
        d.getString("_id"),
        d.getString("username"),
        d.getString("email"),
        d.getInteger("age")
        );
    }
    @Override
    public void insert(User user) {
        collection.insertOne(toDocument(user));
    }
    @Override
    public User findById(String id) {
        Document d = collection.find(Filters.eq("_id", id)).first();
        return fromDocument(d);
    }
    @Override
    public User findByEmail(String email) {
        Document d = collection.find(Filters.eq("email", email)).first();
        return fromDocument(d);
    }
    @Override
    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        for (Document d : collection.find()) {
            users.add(fromDocument(d));
        }
        return users;
    }
    @Override
    public void update(User user) {
        collection.updateOne(
        Filters.eq("_id", user.getId()),
        Updates.combine(
        Updates.set("username", user.getUsername()),
        Updates.set("email", user.getEmail()),
        Updates.set("age", user.getAge())
        )
        );
    }
    @Override
    public void delete(String id) {
        collection.deleteOne(Filters.eq("_id", id));
    }
    
}