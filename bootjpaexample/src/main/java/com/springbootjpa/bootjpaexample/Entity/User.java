package com.springbootjpa.bootjpaexample.Entity;

// import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int UserId;
    private String UserName;
    private String city;
    private String status;
    private int sal;

    public User() {
    }

    public User(int userId, String userName, String city, String status, int sal) {
        UserId = userId;
        UserName = userName;
        this.city = city;
        this.status = status;
        this.sal = sal;
    }

    public int getUserId() {
        return UserId;
    }

    public void setUserId(int userId) {
        UserId = userId;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getSal() {
        return sal;
    }

    public void setSal(int sal) {
        this.sal = sal;
    }

    @Override
    public String toString() {
        return "User [UserId=" + UserId + ", UserName=" + UserName + ", city=" + city + ", status=" + status + "]";
    }

}