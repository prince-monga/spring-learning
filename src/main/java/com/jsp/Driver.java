package com.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
    public static void main(String[] args) {

//        ApplicationContext context =
//                new ClassPathXmlApplicationContext("config.xml");
        ConfigurableApplicationContext context =
                new ClassPathXmlApplicationContext("config.xml");
        Person person = (Person) context.getBean("person");

          person.m3();
          context.close();
        System.out.println("Container Destory!");

        //Life Cycle Of bean--
        // 1st of call init method  ex. m1();
        //then run our code         ex. m3();
        //then context close and run Destroy method ex. m2();



//        Person person1 = (Person) context.getBean("person1");
//
//        person.get();
//        System.out.println("-----------------");
//        person1.get();
    }
}
