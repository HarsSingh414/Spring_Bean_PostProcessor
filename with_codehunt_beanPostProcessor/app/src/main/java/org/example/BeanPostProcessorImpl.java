package org.example;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

public class BeanPostProcessorImpl implements org.springframework.beans.factory.config.BeanPostProcessor {
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if ( bean instanceof controller){
            System.out.println("controller initialized succesfully");
        }
        else if(bean instanceof Service){
            System.out.println(" service initialized succesfully");
        }
        else {
            Dao dao =(Dao)bean;
            String result=dao.init();
            if (result==null){
                System.out.println("dao failed to initialized ");
            }
            else if (result.equals("connection established")) {
                System.out.println("dao initialized succesfully");
            }
            else {
                System.out.println("dao failded to initialized");
            }
        }
         return bean;
    }

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        if ( bean instanceof controller){
            System.out.println("controller initialized with id;  " +beanName);
        }
        else if(bean instanceof Service){
            System.out.println(" service initialized with id : " +beanName);
        }
        else {
            System.out.println(" dao initialized with id : " +beanName);

        }
        return bean;
    }
}
