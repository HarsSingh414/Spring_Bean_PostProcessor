package org.example;

import javax.crypto.spec.PSource;

public class controller {
    private Service service;


    public void setService(Service service) {
        this.service = service;
    }
    public void testService(){
        System.out.println("controlled called");
        service.testService();
    }
}
