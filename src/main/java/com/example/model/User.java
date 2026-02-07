package com.example.model;

public class User {
    private String id;
    private String username;
    private String email;
    private int age;
    public User() {}
    public User(String id, String username,int age) {
        this.id = id;
        this.username = username;
        this.age = age;
    }
     public User(String id, String username,String email,int age) {
        this.id = id;
        this.username = username;
        this.age = age;
        this.email = email;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}