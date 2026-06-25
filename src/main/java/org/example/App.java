package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");
        Dev dev=context.getBean(Dev.class);
//      System.out.println(dev.age);
//        dev.setAge(21);
//        System.out.println(dev.getAge());
        dev.build();



    }
}
