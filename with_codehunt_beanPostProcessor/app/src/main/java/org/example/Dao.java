package org.example;

import jakarta.annotation.PostConstruct;

public class Dao {
    private String connection;

    @PostConstruct
    public String init(){
        String connection="connection is established";
        this.connection=null;
        return connection;
    }

    public void testDao(){
        System.out.println("dao called" + connection);
    }
}
