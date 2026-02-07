package com.example;

import com.example.model.DatabaseConnectionProvider;
import com.example.model.User;
import com.example.model.DAO.UserDao;
import com.example.model.DAO.UserDao2;
import com.example.model.DAO.UserDaoImpl;
import com.mongodb.ErrorCategory;
import com.mongodb.MongoWriteException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;


import org.bson.Document;

public class App {
    public static void main(String[] args) {
        
        
        //UserDao userDao = new UserDao();
        //Insert 
         /*
        User u = new User("U001", "Imad", 32);
        userDao.insert(u);
         
        //Find
        User result = userDao.findById("U001");
        System.out.println("User trouvé : " + result.getUsername());
        // Update
        */
        //userDao.updateEmail("U001", "saad@gmail.com");
        // Delete
        //userDao.delete("U001");
        UserDao2 dao = new UserDaoImpl();

        // INSERT
        User user = new User("U1111112", "Saaid", "saaid@gmail.com", 28);
        try {
            dao.insert(user);
            System.out.println("Utilisateur inséré : " + user.getUsername());
        } catch (MongoWriteException e) {
            if (e.getError().getCategory() == ErrorCategory.DUPLICATE_KEY) {
                System.out.println("Email déjà utilisé");
            }
        }
        
        

        // UPDATE
        user.setUsername("niima Updated");
        user.setAge(30);
        dao.update(user);
        System.out.println("Utilisateur mis à jour : " + user.getUsername());
       
    }
}
