package org.example;

public class Service {
    private Dao dao;

    public void setDao(Dao dao) {
        this.dao = dao;
    }
    public void testService(){
        System.out.println("service called");
        dao.testDao();
    }
}
